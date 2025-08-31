package id.co.deval.torajapattern.fragments

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.fragment.app.activityViewModels
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.transition.TransitionInflater
import id.co.deval.torajapattern.adapter.RoundedMenuAdapter
import dagger.hilt.android.AndroidEntryPoint
import id.co.deval.torajapattern.R
import id.co.deval.torajapattern.databinding.FragmentHomeBinding
import java.io.File
import java.util.Date

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */

@AndroidEntryPoint
class HomeFragment : Fragment(), RoundedMenuAdapter.OnItemClickListener {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private var navController: NavController? = null
    private lateinit var latestTmpUri: Uri
    private val resultViewModel: ResultViewModel by activityViewModels()

    val pickMedia =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            if (uri != null) {
                Log.d(TAG, "pickImageGaleri: Selected Uri : $uri")
                resultViewModel.setUri(uri)
                navController?.navigate(R.id.resultFragment)
            } else {
                Log.d(TAG, "pickImageGaleri: No Media Selected")
                Toast.makeText(requireContext(), "No Media Selected", Toast.LENGTH_SHORT).show()
            }
        }


    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { isSuccess ->
            if (isSuccess) {
                resultViewModel.setUri(latestTmpUri)
                navController?.navigate(R.id.resultFragment)
            } else {
                Toast.makeText(requireContext(), "Failed to take picture", Toast.LENGTH_SHORT)
                    .show()
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedElementEnterTransition = TransitionInflater.from(requireContext())
            .inflateTransition(R.transition.title_transition_patedong)
    }

    override fun onCreateView(

        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        navController = Navigation.findNavController(view)
        binding.apply {
            val menuAdapter = RoundedMenuAdapter(this@HomeFragment)
            menuAdapter.setMenus(listOf("Kamera", "Galeri"))
            rvHomeMenu.adapter = menuAdapter

            val fadeAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_anim)
            tvHeaderSubtitle.animation = fadeAnimation
            rvHomeMenu.animation = fadeAnimation
        }

        val onBackCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                requireActivity().finish()
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, onBackCallback)
    }

    private fun takePhoto() {
        latestTmpUri = createImgUri()
        takePicture.launch(latestTmpUri)
    }

    private fun createImgUri(): Uri {
        val image = File(requireActivity().cacheDir, "${Date().time}-toraja.jpg")
        return FileProvider.getUriForFile(
            requireContext(),
            "com.mediapipe.examples.objectdetection",
            image
        )
    }

    companion object {
        const val TAG = "HomeFragment"
    }

    override fun onItemClick(position: Int, size: Int) {
        when (position) {
            0 -> takePhoto()
            1 -> pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))

        }
    }
}