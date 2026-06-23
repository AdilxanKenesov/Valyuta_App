package uz.visionsystemcorp.app.miniapp.presenter.screen.detail

import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.View
import android.widget.PopupMenu
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import dev.androidbroadcast.vbpd.viewBinding
import uz.visionsystemcorp.app.miniapp.R
import uz.visionsystemcorp.app.miniapp.databinding.DetailScreenBinding
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData

@AndroidEntryPoint
class DetailScreen: Fragment(R.layout.detail_screen) {
    private val viewBinding by viewBinding(DetailScreenBinding::bind)
    private val viewModel: DetailViewModel by viewModels<DetailViewModelImpl>()
    private val args: DetailScreenArgs by navArgs()
    private lateinit var fistValyuta: ValyutaData
    private lateinit var secondValyuta: ValyutaData
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val valyutaId = args.id



        viewModel.loadSelectedValyutaData(valyutaId)


        viewModel.selectedValyutaData.observe(viewLifecycleOwner){ data->
            Glide.with(viewBinding.imageFlag.context)
                .load(data.flagUrl)
                .placeholder(R.drawable.img)
                .circleCrop()
                .into(viewBinding.imageFlag)

            viewBinding.textValyuta.text = data.ccy
            viewBinding.editAmount.hint = "1"

            fistValyuta = data

        }
        viewModel.twoValyutecalculate.observe(viewLifecycleOwner){
            viewBinding.valyutaCurs.text = it
        }
        viewModel.selectedValyutaMenu.observe(viewLifecycleOwner){
            Glide.with(viewBinding.imageFlag2.context)
                .load(it.flagUrl)
                .placeholder(R.drawable.img)
                .circleCrop()
                .into(viewBinding.imageFlag2)
            viewBinding.textValyuta2.text = it.ccy
            viewBinding.textConvertedAmount.text = it.rate
            secondValyuta = it
        }

        viewBinding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        viewBinding.valyutaMenu.setOnClickListener { view ->
            viewModel.valyutaData.observe(viewLifecycleOwner) { dataList ->
                if (!dataList.isNullOrEmpty()) {

                    val popupMenu = PopupMenu(ContextThemeWrapper(requireContext(),
                        androidx.appcompat.R.style.Theme_AppCompat_Light
                        ) , view)

                    dataList.forEachIndexed { index, item ->
                        popupMenu.menu.add(0, item.id, index, "${item.ccy} - ${item.ccyNmUz}")
                    }

                    popupMenu.setOnMenuItemClickListener { menuItem ->
                        val selectedId = menuItem.itemId
                        viewModel.selectedMunuByValyutaData(selectedId)
                        true
                    }

                    popupMenu.show()
                }
            }
        }

        viewModel.amountResult.observe(viewLifecycleOwner){
            viewBinding.textConvertedAmount.text = it
        }



        viewBinding.editAmount.addTextChangedListener { text ->
            val first = viewModel.selectedValyutaData.value
            val second = viewModel.selectedValyutaMenu.value

            if (first != null && second != null) {
                viewModel.calculateValyuta(first, second, text.toString())
            }
        }

    }
}