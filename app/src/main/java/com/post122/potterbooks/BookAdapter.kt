package com.post122.potterbooks

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.post122.potterbooks.databinding.ItemBookBinding // PERBAIKAN 1: Typo 'databinding'

class BookAdapter(
    private val items: List<BookWithCover>,
    private val onClick: (BookWithCover) -> Unit
) : RecyclerView.Adapter<BookAdapter.VH>() {

    /**
     * ViewHolder untuk setiap item buku.
     */
    inner class VH(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: BookWithCover) {
            val book = item.book

            binding.tvTitle.text = "${book.number}. ${book.title}"

            binding.tvRelease.text = book.releaseDate ?: "-"

            Glide.with(binding.root)
                .load(item.coverUrl)
                .into(binding.imgCover)

            // Menambahkan click listener pada setiap item di RecyclerView
            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    /**
     * Fungsi ini dipanggil ketika RecyclerView perlu membuat ViewHolder baru.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    /**
     * Fungsi ini dipanggil oleh RecyclerView untuk menampilkan data pada posisi tertentu.
     */
    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    /**
     * Mengembalikan jumlah total item dalam list.
     */
    override fun getItemCount(): Int {
        return items.size
    }
}
