package uz.visionsystemcorp.app.miniapp.presenter.screen.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding
import uz.visionsystemcorp.app.miniapp.R
import uz.visionsystemcorp.app.miniapp.databinding.HomeScreenBinding
import uz.visionsystemcorp.app.miniapp.presenter.adapter.ValyutaAdapter
import uz.visionsystemcorp.app.miniapp.util.NotificationType
import uz.visionsystemcorp.app.miniapp.util.showNotification
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@AndroidEntryPoint
class HomeScreen: Fragment(R.layout.home_screen) {
    private val viewBinding by viewBinding(HomeScreenBinding::bind)
    private val viewModel: HomeViewModel by viewModels<HomeViewModelImpl>()
    private val adapter by lazy { ValyutaAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewBinding.recyclerView.adapter = adapter

        viewModel.loading.observe(viewLifecycleOwner){
            if (it){
                viewBinding.recyclerView.visibility = View.GONE
                viewBinding.progresBar.visibility = View.VISIBLE
            }else{
                viewBinding.recyclerView.visibility = View.VISIBLE
                viewBinding.progresBar.visibility = View.GONE
            }
        }

        viewModel.success.observe(viewLifecycleOwner){
            if (it.isNotBlank())
                requireActivity().showNotification(it, NotificationType.SUCCESS)

        }

        viewModel.error.observe(viewLifecycleOwner){
            if (it.isNotBlank())
                requireActivity().showNotification(it, NotificationType.ERROR)
        }

        viewModel.valyutaData.observe(viewLifecycleOwner){data->
            adapter.submitList(data)
        }

        viewModel.loadValyutaData()

        viewBinding.txtDate.text = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())

        adapter.setOnItemClickListener { data->
            val action = HomeScreenDirections.actionHomeScreenToDetailScreen(data.id)
            findNavController().navigate(action)
        }

    }

}