package com.post122.potterbooks

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.post122.potterbooks.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val repo = BooksRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        binding.progress.visibility = View.VISIBLE

        lifecycleScope.launch {
            val books = repo.fetchMergedBooks()
            binding.progress.visibility = View.GONE

            binding.rvBooks.adapter = BookAdapter(books) { item ->
                val i = Intent(this@MainActivity, DetailActivity::class.java).apply {
                    putExtra("number", item.book.number)
                    putExtra("title", item.book.title)
                    putExtra("releaseDate", item.book.releaseDate)
                    putExtra("description", item.book.description)
                    putExtra("coverUrl", item.coverUrl)
                }
                startActivity(i)
            }
        }
    }
}
