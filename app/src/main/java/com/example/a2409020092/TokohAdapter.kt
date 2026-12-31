
package com.example.a2409020092

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TokohAdapter(
    private val daftarTokoh: List<Tokoh>
) : RecyclerView.Adapter<TokohAdapter.TokohViewHolder>() {

    class TokohViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imgTokoh: ImageView =
            itemView.findViewById(R.id.imgTokoh)

        val tvNamaTokoh: TextView =
            itemView.findViewById(R.id.tvNamaTokoh)

        val tvDeskripsiTokoh: TextView =
            itemView.findViewById(R.id.tvDeskripsiTokoh)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TokohViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tokoh, parent, false)

        return TokohViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TokohViewHolder,
        position: Int
    ) {
        val tokoh = daftarTokoh[position]

        holder.tvNamaTokoh.text = tokoh.nama
        holder.tvDeskripsiTokoh.text = tokoh.deskripsi
        holder.imgTokoh.setImageResource(tokoh.gambar)
    }

    override fun getItemCount(): Int {
        return daftarTokoh.size
    }
}
