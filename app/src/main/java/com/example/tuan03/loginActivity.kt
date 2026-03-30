package com.example.tuan03

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class loginActivity : AppCompatActivity() {
    private lateinit var  edtUserName : EditText
    private lateinit var edtPassword : EditText
    private lateinit var btnLogin : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        edtUserName = findViewById(R.id.edtUserName)
        edtPassword = findViewById(R.id.edtPassword)
        btnLogin = findViewById(R.id.btnLogin)
      btnLogin.setOnClickListener {
          val username = edtUserName.text.toString().trim()
          val password = edtPassword.text.toString().trim()
          if (username.isEmpty() || password.isEmpty())
          {
              Toast.makeText(this,"vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
          } else{
              Toast.makeText(this,"Login successfull!", Toast.LENGTH_SHORT).show()
          }
      }
    }
}