package com.example.islami.fragments.quran

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.R

class SuraNamesAdapter(val suras: ArrayList<SuraDM>,val onClik:(SuraDM)-> Unit) : RecyclerView.Adapter<SuraNamesAdapter.SuraViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuraViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.sura_item, parent, false)
        return SuraViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SuraViewHolder,
        position: Int
    ) {

        val sura = suras[position]
        holder.suraNameEn.text = sura.suraNameAr
        holder.suraNameAr.text = sura.suraNameEn
        holder.suraNumber.text = sura.suraNumber.toString()
        holder.suraVerseNumber.text = "${sura.suraVerseNumber.toString()} verse"
        holder.itemView.setOnClickListener {
            onClik(sura)
        }
    }

    override fun getItemCount(): Int =suras.size

    class SuraViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val suraNameEn = itemView.findViewById<TextView>(R.id.sura_nameEn)
        val suraNameAr = itemView.findViewById<TextView>(R.id.sura_nameAr)
        val suraNumber = itemView.findViewById<TextView>(R.id.sura_number)
        val suraVerseNumber = itemView.findViewById<TextView>(R.id.sura_verse_number)
    }


}
