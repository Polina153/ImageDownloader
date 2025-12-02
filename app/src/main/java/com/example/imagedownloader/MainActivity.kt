package com.example.imagedownloader

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import coil.transform.RoundedCornersTransformation
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.imagedownloader.databinding.ActivityMainBinding
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    private val catUrl =
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS5CvSUtyfnKt6VoLr5N9jt73BktzEG9A2cSE8SSws0cB_J7amJirrYQn2Hz71dF1pZITM&usqp=CAU"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Загрузка с задержкой для избежания SocketException
        binding.glideImageView.postDelayed({ loadWithGlide() }, 100)
        binding.picassoImageView.postDelayed({ loadWithPicasso() }, 200)
        binding.coilImageView.postDelayed({ loadWithCoil() }, 300)
    }

    private fun loadWithGlide() {
        Glide.with(this)
            .load(catUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .timeout(30_000)
            .into(binding.glideImageView)
    }

    private fun loadWithPicasso() {
        Picasso.get()
            .load(catUrl)
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .into(binding.picassoImageView, object : Callback {
                override fun onSuccess() {}
                override fun onError(e: Exception?) {
                    Toast.makeText(this@MainActivity, "Picasso ошибка", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun loadWithCoil() {
        binding.coilImageView.load(catUrl) {
            placeholder(android.R.drawable.progress_indeterminate_horizontal)
            error(android.R.drawable.stat_notify_error)
            crossfade(true)
            transformations(RoundedCornersTransformation(16f)) // Скругленные углы
        }
    }
}