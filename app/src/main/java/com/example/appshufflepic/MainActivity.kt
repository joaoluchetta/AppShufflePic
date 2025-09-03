package com.example.appshufflepic

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.GlideException
import com.example.appshufflepic.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

private val urlList = listOf("https://picsum.photos/id/1015/600/400",
    "https://picsum.photos/id/1025/600/400",
    "https://picsum.photos/id/1035/600/400",
    "https://picsum.photos/id/1045/600/400",
    "https://picsum.photos/id/1055/600/400",
    "https://picsum.photos/id/1065/600/400",
    "https://picsum.photos/id/1075/600/400",
    "https://picsum.photos/id/1085/600/400",
)

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val screenWidth = resources.displayMetrics.widthPixels
        val circularProgressDrawable = CircularProgressDrawable(this)
        circularProgressDrawable.strokeWidth = 5f
        circularProgressDrawable.centerRadius = 400/6f
        circularProgressDrawable.start()

        val shuffle = urlList.random()
        Glide.with(this)
            .load(shuffle)
            .override(screenWidth, screenWidth)
            .placeholder(circularProgressDrawable)
            .error(R.drawable.error_image)
            .centerCrop()
            .into(binding.imageView)

        binding.btnImage.setOnClickListener {
            val newShuffle = urlList.random()
            Glide.with(this)
                .load(newShuffle)
                .override(screenWidth, screenWidth)
                .placeholder(circularProgressDrawable)
                .error(R.drawable.error_image)
                .centerCrop()
                .listener(object : com.bumptech.glide.request.RequestListener<android.graphics.drawable.Drawable> {
                    override fun onLoadFailed(
                        e: GlideException?,
                        model: Any?,
                        target: com.bumptech.glide.request.target.Target<android.graphics.drawable.Drawable>?,
                        isFirstResource: Boolean
                    ): Boolean {
                        Snackbar.make(binding.main, "Erro ao carregar imagem", Snackbar.LENGTH_SHORT).show()
                        return false // retorna false para que o Glide ainda mostre o drawable de erro
                    }

                    override fun onResourceReady(
                        resource: android.graphics.drawable.Drawable?,
                        model: Any?,
                        target: com.bumptech.glide.request.target.Target<android.graphics.drawable.Drawable>?,
                        dataSource: com.bumptech.glide.load.DataSource?,
                        isFirstResource: Boolean
                    ): Boolean {
                        return false
                    }
                })
                .into(binding.imageView)
        }
    }
}