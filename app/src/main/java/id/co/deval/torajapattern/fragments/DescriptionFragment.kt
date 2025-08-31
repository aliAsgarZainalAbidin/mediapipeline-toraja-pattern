package id.co.deval.torajapattern.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.carousel.CarouselLayoutManager
import com.google.android.material.carousel.CarouselSnapHelper
import com.google.android.material.carousel.HeroCarouselStrategy
import id.co.deval.torajapattern.adapter.CarouselAdapter
import dagger.hilt.android.AndroidEntryPoint
import id.co.deval.torajapattern.databinding.FragmentDescriptionBinding


@AndroidEntryPoint
class DescriptionFragment : Fragment() {

    private var _binding: FragmentDescriptionBinding? = null
    private val binding get() = _binding!!
    private val resultViewModel: ResultViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentDescriptionBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val carouselLayoutManager = CarouselLayoutManager(HeroCarouselStrategy())
        val carouselAdapter = CarouselAdapter()

        resultViewModel.setPatternList(resultViewModel.patternList.value)
        carouselAdapter.setItems(resultViewModel.patternList.value)
        binding.mtvDescriptionWord.text = resultViewModel.patternList.value[0].desc

        binding.rvDescriptionImage.apply {
            adapter = carouselAdapter
            layoutManager = carouselLayoutManager

            val snapHelper = CarouselSnapHelper()
            snapHelper.attachToRecyclerView(this)

            addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    super.onScrollStateChanged(recyclerView, newState)

                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        val layoutManager = recyclerView.layoutManager ?: return

                        val snapView = snapHelper.findSnapView(layoutManager)

                        if (snapView != null) {
                            val snapPosition = layoutManager.getPosition(snapView)

                            resultViewModel.updateActivePattern(snapPosition)
                            binding.mtvDescriptionWord.text =
                                resultViewModel.patternList.value[snapPosition].desc
                        }
                    }
                }
            })
        }

        binding.ivDescriptionBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    companion object {
        const val TAG = "DescriptionFragment"
    }
}