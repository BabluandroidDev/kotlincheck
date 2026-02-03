package com.example.kotlintest

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: PostAdapter   // Make sure you created this

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recycler = findViewById(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)

        getPosts()
    }

    private fun getPosts() {
        lifecycleScope.launch {

            try {
                val response: Response<PostResponse> =
                    APIClient.apiService.getPosts()

                if (response.isSuccessful) {
                    val posts = response.body()?.posts

                    if (posts != null) {
                        adapter = PostAdapter(posts)
                        recycler.adapter = adapter

                        for (post in posts) {
                            Log.d("API_RESPONSE", "Title: ${post.title}")
                        }
                    } else {
                        Log.e("API_ERROR", "Response body is null")
                    }

                } else {
                    Log.e("API_ERROR", "Error Code: ${response.code()}")
                }

            } catch (e: Exception) {
                Log.e("API_FAILURE", "Exception: ${e.message}")
            }
        }
    }
}
