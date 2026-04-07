package com.example.modelb

import android.R.attr.text
import android.app.DatePickerDialog
import android.app.ProgressDialog.show
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.modelb.databinding.ActivityMainBinding
import com.example.modelb.databinding.ActivitySoulBinding
import com.google.android.material.datepicker.MaterialDatePicker.Builder.datePicker
import java.util.Calendar

class SoulActivity : AppCompatActivity() {
    lateinit var binding : ActivitySoulBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySoulBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pref = getSharedPreferences("db", MODE_PRIVATE)
        val moon = pref.getInt("moon", 0)

        binding.button.setOnClickListener {
            val c = Calendar.getInstance()
            // 테마 5번(Holo Spinner) 사용, 변수 생성 생략하고 바로 show()까지 한 줄로
            DatePickerDialog(this, android.R.style.Theme_Holo_Light_Dialog, { _, y, m, d ->
                binding.button.text = "${y}년 ${m + 1}월 ${d}일"
            }, c.get(1), c.get(2), c.get(5)).apply {
                datePicker.maxDate = c.timeInMillis // 미래 날짜 금지
                show()
            }
        }
        binding.button2.setOnClickListener {
            if(moon >= 10){
                val intent = Intent(this, SoulresultActivity::class.java)
                startActivity(intent)
            }

        }




    }


}