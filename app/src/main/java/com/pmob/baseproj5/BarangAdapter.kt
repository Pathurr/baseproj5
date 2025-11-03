package com.pmob.baseproj5

import android.R
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pmob.baseproj5.databinding.ItemBarangBinding

class BarangAdapter(private val barangList: List<Barang>):
    RecyclerView.Adapter<BarangAdapter.BarangViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BarangViewHolder {
        val binding = ItemBarangBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BarangViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: BarangViewHolder,
        position: Int
    ) {
        val barang = barangList[position]
        holder.bind(barang)
    }

    override fun getItemCount(): Int {
        return barangList.size
    }

    class BarangViewHolder(private val binding: ItemBarangBinding):
            RecyclerView.ViewHolder(binding.root) {
        fun bind(barang: Barang){
            binding.apply {
                tvNama.text = barang.nama.toString()
                tvJenis.text = barang.jenis.toString()

                itemView.setOnClickListener {
                    val intent = Intent(it.context, DetailActivity::class.java)
                        .putExtra("barang_id", barang.id)
                    it.context.startActivity(intent)
                }
            }
        }

            }

}