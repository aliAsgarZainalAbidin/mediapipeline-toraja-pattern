package id.co.deval.torajapattern.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavOptions
import androidx.navigation.fragment.FragmentNavigatorExtras
import androidx.navigation.fragment.findNavController
import com.google.android.material.textview.MaterialTextView
import id.co.deval.torajapattern.R
import id.co.deval.torajapattern.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class SplashFragment : Fragment() {

    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Handler(Looper.getMainLooper()).postDelayed({
            val mtvGreeting = view.findViewById<MaterialTextView>(R.id.tv_header_greeting)
            val extras = FragmentNavigatorExtras(
                mtvGreeting to "title_transition_patedong"
            )

            val option = NavOptions.Builder()
                .setPopUpTo(R.id.permissions_fragment, true)
                .build()
            findNavController().navigate(R.id.homeFragment, null, option, extras)
        }, 1600)
    }

    companion object {
        const val TAG = "SplashFragment"
    }
}