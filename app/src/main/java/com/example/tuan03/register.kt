package com.example.tuan03

import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.intellij.lang.annotations.Pattern
import java.time.LocalDate
import java.time.Month
import java.util.Locale

class register : AppCompatActivity() {
    private lateinit var edtFulName : EditText
    private lateinit var tvDob : TextView
    private lateinit var btnDob : Button
    private lateinit var rgGender : RadioGroup
    private lateinit var edtEmail : EditText
    private lateinit var edtPhone : EditText
    private lateinit var edtAdress : EditText
    private lateinit var btnregister: Button
    private lateinit var btnCancel : Button
    private var selectedDobMillis : Long? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        edtFulName = findViewById(R.id.edtFullName)
        tvDob = findViewById(R.id.tvDob)
        btnDob  = findViewById(R.id.btnDob)
        rgGender = findViewById(R.id.rgGender)
        edtEmail = findViewById(R.id.edtEmail)
        edtPhone = findViewById(R.id.edtPhone)
        edtAdress = findViewById(R.id.edtAdress)
        btnregister = findViewById(R.id.btnRegister)
        btnCancel = findViewById(R.id.btnCancel)

        btnDob.setOnClickListener {
            openDatePicker()
        }
        btnregister.setOnClickListener {
            if (validateFrom()){
                Toast.makeText(this,"Đăng ký thành công", Toast.LENGTH_SHORT).show()
                val intent = Intent (this,loginActivity ::class.java)
                startActivity(intent)
                finish()
            }
        }
        btnCancel.setOnClickListener {
            resetFrom()
            Toast.makeText(this,"Đã hủy", Toast.LENGTH_SHORT).show()
        }
    }
    private fun openDatePicker()
    {
        val cal = Calendar.getInstance()
        val y = cal.get(Calendar.YEAR)
        val m = cal.get(Calendar.MONTH)
        val d = cal.get(Calendar.DAY_OF_MONTH)
        val dpd = DatePickerDialog(this,{_,year,month,dayOfmonth ->
            val sel = Calendar.getInstance()
            sel.set(year,month,dayOfmonth)
            selectedDobMillis = sel.timeInMillis
            tvDob.text = formatDate(dayOfmonth,month + 1 ,year )
        },y,m,d)
        dpd.datePicker.maxDate = Calendar.getInstance().timeInMillis
        dpd.show()
    }
    private fun validateFrom() : Boolean {
        val name = edtFulName.text.toString().trim()
        val email = edtEmail.text.toString().trim()
        val phone = edtPhone.text.toString().trim()
        val address = edtAdress.text.toString().trim()
        val radioId = rgGender.checkedRadioButtonId
        if (name.isEmpty()) {
            edtFulName.error = "Vui lòng nhập họ tên"
            edtFulName.requestFocus()
            return false

        }
        if (selectedDobMillis == null) {
            Toast.makeText(this, "Vui lòng chọn ngày sinh", Toast.LENGTH_SHORT).show()
            return false
        } else{
            val now = Calendar.getInstance()
            val dobCal = Calendar.getInstance().apply { timeInMillis = selectedDobMillis !!  }
            var age = now.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR)
            if (now.get(Calendar.DAY_OF_YEAR) < dobCal.get(Calendar.DAY_OF_YEAR))
                age--
            if (age < 6) {
                Toast.makeText(this, "người dùng phải có ít nhất 6 tuổi", Toast.LENGTH_SHORT).show()
                return false
            }
        }
        if ( radioId == -1)
        {
            Toast.makeText(this,"Vui lòng chọn giới tính", Toast.LENGTH_SHORT).show()
            return false
        }
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches())
        {
            edtEmail.error="Email không hợp lệ"
            edtEmail.requestFocus()
            return false
        }
        if (phone.isEmpty() || !phone.matches(Regex("^[0-9]{7,15}$")))
        {
            edtPhone.error="SĐT không hợp lệ (7-15) số "
            edtPhone.requestFocus()
            return false
        }
        if (address.isEmpty())
        {
            edtAdress.error="Vui lòng nhập địa chỉ"
            edtAdress.requestFocus()
            return false
        }
        return true
    }
    private fun formatDate(day: Int,month: Int,year :Int): String{
        return String.format(Locale.getDefault(),"%02d/%02d/%04d",day,month,year)
    }
    private fun resetFrom()
    {
        edtFulName.text.clear()
        tvDob.text="chọn ngày"
        selectedDobMillis = null
        rgGender.clearCheck()
        edtEmail.text.clear()
        edtPhone.text.clear()
        edtAdress.text.clear()
    }



}


