package id.co.deval.torajapattern.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.co.deval.torajapattern.R
import id.co.deval.torajapattern.databinding.ItemRvFirstMenuBinding

class RoundedMenuAdapter(
    private var onClickListener: OnItemClickListener
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var menus: List<String> = listOf()

    class RoundedMenuViewHolder(var binding: ItemRvFirstMenuBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return RoundedMenuViewHolder(ItemRvFirstMenuBinding.inflate(inflater))
    }

    override fun getItemCount(): Int {
        return menus.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val menu = menus[position]
        if (holder is RoundedMenuViewHolder) {
            if (position == menus.lastIndex) {
                holder.binding.ivItemrvCamera.setImageResource(R.drawable.images)
                holder.binding.root.setBackgroundResource(R.drawable.bg_right_rounded_menu)

            } else {
                holder.binding.ivItemrvCamera.setImageResource(R.drawable.camera)
                holder.binding.root.setBackgroundResource(R.drawable.bg_left_rounded_menu)
            }

            holder.binding.root.setOnClickListener {
                onClickListener.onItemClick(position, menu.length)
            }
        }
    }

    fun setMenus(menus: List<String>) {
        this.menus = menus
        notifyDataSetChanged()
    }

    interface OnItemClickListener {
        fun onItemClick(position: Int, size : Int)
    }
}