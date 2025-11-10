package com.example.baitap01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.util.* // Import để sử dụng Locale

class MainActivity : AppCompatActivity() {

    // Sửa lỗi cảnh báo: Sử dụng const val cho hằng số (trong companion object)
    companion object {
        private const val TAG = "Baitap01Log"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Gọi chức năng 4: In Log số chẵn/lẻ
        processArrayList()

        // Ánh xạ View cho chức năng 5 (Đảo chuỗi) - KHÔNG CẦN SỬA, VÌ ĐÃ SỬA XML
        val etInput = findViewById<EditText>(R.id.et_input)
        val btnProcess = findViewById<Button>(R.id.btn_process)
        val tvResult = findViewById<TextView>(R.id.tv_result)

        // Xử lý sự kiện click nút Button
        btnProcess.setOnClickListener {
            val inputString = etInput.text.toString()
            if (inputString.isBlank()) {
                Toast.makeText(this, "Vui lòng nhập chuỗi ký tự.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val reversedAndUpper = reverseAndUppercaseString(inputString)

            // Hiển thị kết quả lên TextView
            tvResult.text = reversedAndUpper

            // Hiển thị kết quả lên Toast
            Toast.makeText(this, "Chuỗi đảo ngược: $reversedAndUpper", Toast.LENGTH_LONG).show()
        }
    }

    /**
     * Chức năng 4: Nhập mảng số, in ra Log.d các số lẻ và số chẵn.
     */
    private fun processArrayList() {
        val numberList = arrayListOf(1, 2, 7, 10, 15, 20) // Cách tạo ArrayList nhanh hơn

        val oddNumbers = mutableListOf<Int>()
        val evenNumbers = mutableListOf<Int>()

        for (number in numberList) {
            if (number % 2 == 0) {
                evenNumbers.add(number)
            } else {
                oddNumbers.add(number)
            }
        }

        // In ra Log.d
        Log.d(TAG, "Mảng ban đầu: $numberList")
        Log.d(TAG, "Số lẻ: $oddNumbers")
        Log.d(TAG, "Số chẵn: $evenNumbers")
    }

    /**
     * Chức năng 5: Đảo ngược chuỗi (theo từ) và in hoa.
     */
    private fun reverseAndUppercaseString(s: String): String {
        // 1. Chuyển chuỗi thành chữ hoa
        val upperCaseString = s.uppercase(Locale.ROOT)

        // 2. Tách chuỗi thành các từ
        // "\\s+" là biểu thức chính quy tách theo 1 hoặc nhiều khoảng trắng
        val words = upperCaseString.split("\\s+".toRegex())

        // 3. Đảo ngược thứ tự các từ
        val reversedWords = words.reversed()

        // 4. Nối các từ lại thành chuỗi, cách nhau bằng khoảng trắng
        return reversedWords.joinToString(" ")
    }
}