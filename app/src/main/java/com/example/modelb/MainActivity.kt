package com.example.modelb

import android.R.attr.text
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.modelb.databinding.ActivityMainBinding
import com.example.modelb.databinding.ActivitySoulBinding
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.imageView9.setOnClickListener {
            val intent = Intent(this, MoonActivity::class.java)
            startActivity(intent)
        }

        binding.imageButton.setOnClickListener {
            val intent = Intent(this, SoulActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // 데이터 불러오기
        val pref = getSharedPreferences("db", MODE_PRIVATE)
        val moon = pref.getInt("moon", 0)
        // 화면에 보여주기 (ID는 본인 레이아웃에 맞게 수정)
        binding.textView6.text = moon.toString()
    }

}