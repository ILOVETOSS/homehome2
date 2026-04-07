package com.example.modelb // <--- 이 줄이 반드시 맨 위에 있어야 함!

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.modelb.databinding.ActivitySoulresultBinding
import org.json.JSONArray

class SoulresultActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySoulresultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySoulresultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val soulNumber = intent.getIntExtra("soulNumber", 1)

        try {
            val jsonString = assets.open("soul_cards_data.json").bufferedReader().use { it.readText() }
            val jsonArray = JSONArray(jsonString)

            // 데이터 범위 안전하게 체크 (1~9 사이)
            if (soulNumber > 0 && soulNumber <= jsonArray.length()) {
                val card = jsonArray.getJSONObject(soulNumber - 1)
                binding.textView8.text = card.getString("name")
                binding.textView12.text = card.getString("storytelling")

                val imgName = card.getString("image")
                val resId = resources.getIdentifier(imgName, "drawable", packageName)
                if (resId != 0) {
                    binding.imageView13.setImageResource(resId)
                }
            }
        } catch (e: Exception) { e.printStackTrace() }

        // 5초 뒤 화면 전환
        Handler(Looper.getMainLooper()).postDelayed({
            // 기존 로딩 UI 숨기기
            binding.fimageView10.visibility = View.GONE
            binding.ftextView3.visibility = View.GONE
            binding.fimageView12.visibility = View.GONE

            // 결과 UI 보이기
            binding.imageView13.visibility = View.VISIBLE
            binding.imageView14.visibility = View.VISIBLE
            binding.textView8.visibility = View.VISIBLE
            binding.textView9.visibility = View.VISIBLE
            binding.textView10.visibility = View.VISIBLE
            binding.textView12.visibility = View.VISIBLE
            binding.button3.visibility = View.VISIBLE
        }, 5000)

        binding.button3.setOnClickListener { finish() }
    }
}