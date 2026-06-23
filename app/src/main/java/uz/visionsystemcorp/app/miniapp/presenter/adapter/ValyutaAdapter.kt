package uz.visionsystemcorp.app.miniapp.presenter.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import uz.visionsystemcorp.app.miniapp.R
import uz.visionsystemcorp.app.miniapp.databinding.ItemValyutaBinding
import uz.visionsystemcorp.app.miniapp.domain.model.ValyutaData

class ValyutaAdapter: ListAdapter<ValyutaData, ValyutaAdapter.ValyutaViewHolder>(ValyutaDiffUtil) {

    private var onItemClick: ((ValyutaData) -> Unit)? = null

    fun setOnItemClickListener(block: (ValyutaData) -> Unit){
        onItemClick = block
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ValyutaViewHolder {
        return ValyutaViewHolder(ItemValyutaBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ValyutaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object ValyutaDiffUtil: DiffUtil.ItemCallback<ValyutaData>(){
        override fun areItemsTheSame(oldItem: ValyutaData, newItem: ValyutaData): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ValyutaData, newItem: ValyutaData): Boolean {
            return oldItem == newItem
        }

    }
    inner class ValyutaViewHolder(private val viewBinding: ItemValyutaBinding): RecyclerView.ViewHolder(viewBinding.root){
        fun bind(data: ValyutaData){
            Glide.with(viewBinding.imageFlag.context)
                .load(data.flagUrl)
                .placeholder(R.drawable.img)
                .circleCrop()
                .into(viewBinding.imageFlag)


            viewBinding.txtValyutaType.text = data.ccy
            viewBinding.txtValyutaInfo.text = data.ccyNmUz
            if (data.nominal != "1"){
                viewBinding.textValyutaToUz.text = "${data.nominal} ${data.ccy} = ${data.rate} UZS"
            }else{
                viewBinding.textValyutaToUz.text = "${data.rate} UZS"
            }

            val diffValue = data.diff.toDoubleOrNull() ?: 0.0
            viewBinding.textValyutaProcent.text = "${data.diff}%"

            if (diffValue < 0) {
                viewBinding.iconStatus.setImageResource(R.drawable.ic_past)
            } else {
                viewBinding.iconStatus.setImageResource(R.drawable.ic_tepa)
            }
            viewBinding.root.setOnClickListener {
                onItemClick?.invoke(data)
            }
        }
    }
}