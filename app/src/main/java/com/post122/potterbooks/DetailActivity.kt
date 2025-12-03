package com.post122.potterbooks

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.post122.potterbooks.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvDetailTitle.text = intent.getStringExtra("title")
        binding.tvDetailRelease.text = intent.getStringExtra("releaseDate")
        binding.tvDetailDesc.text = intent.getStringExtra("description")

        Glide.with(this)
            .load(intent.getStringExtra("coverUrl"))
            .into(binding.imgDetailCover)
    }
}
