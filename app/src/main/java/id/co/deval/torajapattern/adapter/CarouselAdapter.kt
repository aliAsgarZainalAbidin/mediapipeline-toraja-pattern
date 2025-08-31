package id.co.deval.torajapattern.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.co.deval.torajapattern.databinding.ItemRvImageBinding
import id.co.deval.torajapattern.util.PatternType

class CarouselAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items: List<PatternType> = emptyList()

    class CarouselViewHolder(var binding: ItemRvImageBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(data: PatternType) {
            binding.mtvCarouselTitle.text = data.name
            binding.ivCarouselImg.setImageBitmap(data.bitmap)
            val conf = data.conf?.replace(',','.')?.toFloat()?.times(100)
            binding.mtvCarouselSubtitle.text = "Conffidence $conf%"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = ItemRvImageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarouselViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val data = items[position]
        (holder as CarouselViewHolder).bind(data)
    }

    override fun getItemCount(): Int = items.size

    fun setItems(items: List<PatternType>) {
        this.items = items
    }

}