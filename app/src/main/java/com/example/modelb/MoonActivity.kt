package com.example.modelb

import android.R.attr.text
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.modelb.databinding.ActivityMainBinding
import com.example.modelb.databinding.ActivityMoonBinding

class MoonActivity : AppCompatActivity() {
    private var moon = 0
    private lateinit var binding: ActivityMoonBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoonBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // [불러오기] 앱 켜자마자 저장된 값 가져옴
        val pref = getSharedPreferences("db", MODE_PRIVATE)
        moon = pref.getInt("moon", 0)
        binding.textView.text = moon.toString() // 화면에 표시

        binding.m1.setOnClickListener {
            moon += 10
            // [저장하기]
            pref.edit().putInt("moon", moon).apply()
            // [화면갱신]
            Toast.makeText(this, "10개 구매완료", Toast.LENGTH_SHORT).show()
            binding.textView.text = moon.toString()
        }
        binding.m2.setOnClickListener {
            moon += 20
            // [저장하기]
            pref.edit().putInt("moon", moon).apply()
            // [화면갱신]
            Toast.makeText(this, "10개 구매완료", Toast.LENGTH_SHORT).show()
            binding.textView.text = moon.toString()
        }
        binding.m3.setOnClickListener {
            moon += 30
            // [저장하기]
            pref.edit().putInt("moon", moon).apply()
            // [화면갱신]
            Toast.makeText(this, "10개 구매완료", Toast.LENGTH_SHORT).show()
            binding.textView.text = moon.toString()
        }

        binding.imageView11.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("moon",moon)
            startActivity(intent)
        }




    }
}