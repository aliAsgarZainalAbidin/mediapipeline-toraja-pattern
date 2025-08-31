package id.co.deval.torajapattern.fragments

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import id.co.deval.torajapattern.R
import id.co.deval.torajapattern.databinding.FragmentResultBinding
import id.co.deval.torajapattern.ObjectDetectorHelper
import id.co.deval.torajapattern.util.MediaType
import id.co.deval.torajapattern.util.PatternType
import com.google.mediapipe.tasks.vision.core.RunningMode
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService

@AndroidEntryPoint
class ResultFragment : Fragment(), ObjectDetectorHelper.DetectorListener {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    private lateinit var backgroundExecutor: ScheduledExecutorService
    private lateinit var objectDetectorHelper: ObjectDetectorHelper
    private val resultViewModel: ResultViewModel by activityViewModels()

    private var hasNavigated = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        runDetectionOnImage(resultViewModel.currentUri)
        resultViewModel.loadPatternLabels(requireContext())
//        startSwipeAnimation()

        binding.apply {
            mlResultContainer.enableTransition(R.id.transition_swipe_up, false)
            mlResultContainer.addTransitionListener(object : MotionLayout.TransitionListener {
                override fun onTransitionStarted(
                    motionLayout: MotionLayout?,
                    startId: Int,
                    endId: Int
                ) {
                }

                override fun onTransitionChange(
                    motionLayout: MotionLayout?,
                    startId: Int,
                    endId: Int,
                    progress: Float
                ) {
                }

                override fun onTransitionCompleted(motionLayout: MotionLayout?, currentId: Int) {
                    if (currentId == R.id.end && !hasNavigated) {
                        hasNavigated = true
                        findNavController().navigate(R.id.descriptionFragment)
                    }
                }

                override fun onTransitionTrigger(
                    motionLayout: MotionLayout?,
                    triggerId: Int,
                    positive: Boolean,
                    progress: Float
                ) {
                }

            })

            ivResultBack.setOnClickListener {
                findNavController().popBackStack()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        hasNavigated = false
        binding.mlResultContainer.transitionToStart()
    }

    private fun startSwipeAnimation() {
        val translationY =
            ObjectAnimator.ofFloat(binding.ivResultSwipeup, "translationY", 0f, -80f).apply {
                duration = 1000
                repeatCount = ValueAnimator.INFINITE
                repeatMode = ValueAnimator.RESTART
            }

        val alpha = ObjectAnimator.ofFloat(binding.ivResultSwipeup, "alpha", 1f, 0f).apply {
            duration = 1000
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
        }

        val animatorSet = AnimatorSet().apply {
            interpolator = AccelerateDecelerateInterpolator()
            playTogether(translationY, alpha)
        }

        animatorSet.start()
    }

    private fun runDetectionOnImage(uri: Uri) {
        binding.overlay.setRunningMode(RunningMode.IMAGE)
        backgroundExecutor = Executors.newSingleThreadScheduledExecutor()
        updateDisplayView(MediaType.IMAGE)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(
                requireActivity().contentResolver,
                uri
            )
            ImageDecoder.decodeBitmap(source)
        } else {
            MediaStore.Images.Media.getBitmap(
                requireActivity().contentResolver,
                uri
            )
        }
            .copy(Bitmap.Config.ARGB_8888, true)
            ?.let { bitmap ->
                binding.sivResultContainer.setImageBitmap(bitmap)

                // Run object detection on the input image
                backgroundExecutor.execute {

                    objectDetectorHelper =
                        ObjectDetectorHelper(
                            context = requireContext(),
                            threshold = ObjectDetectorHelper.THRESHOLD_DEFAULT,
                            currentDelegate = ObjectDetectorHelper.DELEGATE_CPU,
                            currentModel = ObjectDetectorHelper.MODEL_EFFICIENTDETV0,
                            maxResults = ObjectDetectorHelper.MAX_RESULTS_DEFAULT,
                            runningMode = RunningMode.IMAGE,
                            objectDetectorListener = this
                        )

                    objectDetectorHelper.detectImage(bitmap)
                        ?.let { resultBundle ->
                            activity?.runOnUiThread {
                                binding.overlay.setResults(
                                    resultBundle.results[0],
                                    bitmap.height,
                                    bitmap.width,
                                    resultBundle.inputImageRotation
                                )

                                val patterns: MutableList<PatternType> = mutableListOf()
                                val result = resultBundle.results[0]
                                if (result.detections().isNotEmpty()){
                                    binding.mlResultContainer.enableTransition(R.id.transition_swipe_up, true)
                                    binding.mlResultContainer.transitionToStart()
                                }

                                for (detection in result.detections()) {
                                    val croppedImg = objectDetectorHelper.cropDetectedObjects(bitmap, detection)
                                    val category = detection.categories()[0]
                                    val confi = String.format("%.2f", category.score())
                                    patterns.add(
                                        PatternType(
                                            category.categoryName(),
                                            null,
                                            confi,
                                            croppedImg
                                        )
                                    )
                                }
                                resultViewModel.setPatternList(patterns)
                            }
                        } ?: run {
                        Log.e(TAG, "Error running object detection.")
                    }

                    objectDetectorHelper.clearObjectDetector()
                }
            }
    }


    private fun updateDisplayView(mediaType: MediaType) {
        binding.overlay.clear()
        binding.sivResultContainer.visibility =
            if (mediaType == MediaType.IMAGE) View.VISIBLE else View.GONE
    }

    override fun onError(error: String, errorCode: Int) {
        activity?.runOnUiThread {
            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun detectError() {
        activity?.runOnUiThread {
            updateDisplayView(MediaType.UNKNOWN)
        }
    }


    override fun onResults(resultBundle: ObjectDetectorHelper.ResultBundle) {

    }

    companion object {
        const val TAG = "ResultFragment"
    }

}