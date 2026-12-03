package com.example.a26lttd02_act88_2415053122231

import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter(
    private val ds: List<VatTu>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VH>(){
    class VH(v:View) : RecyclerView.ViewHolder(v){
        val txt: TextView = v.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1,parent,false)
        return VH(v)
    }

    override fun getItemCount(): Int = ds.size
    override fun onBindViewHolder(holder: VH, position: Int) {
        val v = ds[position]
        holder.txt.text =
            "${v.maVatTu_2231} - ${v.tenVatTu_2231} - ${v.tenVietTat_2231} - ton dau ${v.tonDau_2231} - ${v.nhomTon_2231}"
        holder.itemView.setOnClickListener { onClick(v.maVatTu_2231) }
    }
    }