package com.example.chuyen_activity;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtUsername;
    private EditText edtPassword;
    private Button btnLogin;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Layout Login

        // 1. Ánh xạ các thành phần giao diện
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // 2. Thiết lập sự kiện click cho nút Đăng nhập
        btnLogin.setOnClickListener(v -> {
            loginAndTransfer();
        });
    }

    private void loginAndTransfer() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }


        User loggedInUser = new User(
                username,
                "Tên Hồ Sơ: " + username.toUpperCase(),
                "email_" + username + "@test.com",
                "+84 901 234 567"
        );


        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);


        intent.putExtra("USER_DATA", loggedInUser);


        startActivity(intent);
    }
}