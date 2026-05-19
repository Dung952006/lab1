package com.example.kotlinquickguide

import android.os.Bundle
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tạo TextView để hiển thị kết quả
        val textView = TextView(this).apply {
            textSize = 16f
            setPadding(40, 40, 40, 40)
        }

        // Dùng ScrollView để có thể cuộn khi nội dung quá dài
        val scrollView = ScrollView(this)
        scrollView.addView(textView)

        val result = StringBuilder()

        result.append("===== HƯỚNG DẪN KOTLIN NHANH =====\n\n")

        // -----------------------------
        // Biến số (Variables)
        // -----------------------------
        val name = "Dũng"
        var age = 20

        result.append("Tên: $name\n")
        result.append("Tuổi: $age\n\n")

        // -----------------------------
        // Kiểu dữ liệu (Data Types)
        // -----------------------------
        val height: Double = 1.68
        val isStudent: Boolean = true

        result.append("Chiều cao: $height m\n")
        result.append("Là sinh viên: ${if (isStudent) "Đúng" else "Không"}\n\n")

        // -----------------------------
        // Chuỗi (String)
        // -----------------------------
        val school = "Đại học Duy Tân"

        result.append("Trường: $school\n")
        result.append("Số ký tự: ${school.length}\n")
        result.append("In hoa: ${school.uppercase()}\n\n")

        // -----------------------------
        // Toán học (Math)
        // -----------------------------
        val a = 10
        val b = 5

        result.append("Toán học: $a và $b\n")
        result.append("- Tổng: ${a + b}\n")
        result.append("- Hiệu: ${a - b}\n")
        result.append("- Tích: ${a * b}\n")
        result.append("- Thương: ${a / b}\n\n")

        // -----------------------------
        // Câu lệnh If Else
        // -----------------------------
        result.append("Kiểm tra độ tuổi: ")
        if (age >= 18) {
            result.append("Người lớn\n\n")
        } else {
            result.append("Trẻ em\n\n")
        }

        // -----------------------------
        // Cấu trúc When (Thay thế Switch)
        // -----------------------------
        val score = 8
        result.append("Xếp loại (Điểm $score): ")
        when (score) {
            10 -> result.append("Xuất sắc\n\n")
            8, 9 -> result.append("Giỏi\n\n")
            5, 6, 7 -> result.append("Khá/Trung bình\n\n")
            else -> result.append("Yếu\n\n")
        }

        // -----------------------------
        // Vòng lặp For
        // -----------------------------
        result.append("Vòng lặp For (1 đến 5):\n")
        for (i in 1..5) {
            result.append("Số: $i  ")
        }
        result.append("\n\n")

        // -----------------------------
        // Mảng (Arrays) & Danh sách (List)
        // -----------------------------
        val fruits = arrayOf("Táo", "Chuối", "Cam")
        result.append("Danh sách trái cây:\n")
        for (fruit in fruits) {
            result.append("- $fruit\n")
        }
        result.append("\n")

        // -----------------------------
        // Hàm (Function)
        // -----------------------------
        val total = sum(15, 25)
        result.append("Gọi hàm sum(15, 25): $total\n\n")

        // -----------------------------
        // Nullable (An toàn biến Null)
        // -----------------------------
        var text: String? = null
        result.append("Kiểm tra Null: ${text?.length ?: "Dữ liệu trống"}\n")
        text = "Kotlin rất hay"
        result.append("Sau khi gán: ${text?.length} ký tự\n\n")

        // -----------------------------
        // Lớp và Đối tượng (Class & Object)
        // -----------------------------
        val student = Student("Dũng", 20)
        result.append("Đối tượng Student:\n${student.showInfo()}\n")

        // -----------------------------
        // Kế thừa (Inheritance)
        // -----------------------------
        val dog = Dog()
        result.append("Kế thừa (Lớp Dog): ${dog.sound()}\n\n")

        // -----------------------------
        // Xử lý ngoại lệ (Exception Handling)
        // -----------------------------
        try {
            val divide = 10 / 0
            result.append("Kết quả chia: $divide\n")
        } catch (e: Exception) {
            result.append("Lỗi toán học: Không thể chia cho 0!\n")
        }

        result.append("\n===== KẾT THÚC CHƯƠNG TRÌNH =====")

        // Hiển thị toàn bộ nội dung lên màn hình
        textView.text = result.toString()
        setContentView(scrollView)
    }

    // Hàm cộng hai số
    fun sum(x: Int, y: Int): Int {
        return x + y
    }

    // Lớp Student
    class Student(val name: String, val age: Int) {
        fun showInfo(): String {
            return " + Tên: $name\n + Tuổi: $age"
        }
    }

    // Lớp cha
    open class Animal {
        open fun sound(): String = "Tiếng động vật"
    }

    // Lớp con kế thừa
    class Dog : Animal() {
        override fun sound(): String = "Gâu Gâu!"
    }
}