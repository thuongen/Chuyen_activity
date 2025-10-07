package com.example.chuyen_activity; // Đảm bảo package name của bạn là đúng

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Quan trọng: import lớp Binding được tạo ra từ activity_profile.xml
import com.example.chuyen_activity.databinding.ActivityProfileBinding;

public class ProfileActivity extends AppCompatActivity {

    // Khai báo biến binding
    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Khởi tạo View Binding
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // GỌI HÀM ĐỂ HIỂN THỊ DỮ LIỆU
        displayUserProfile();

        // Xử lý sự kiện khi nhấn nút Setting để quay về
        binding.btnSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void displayUserProfile() {
        // 1. Lấy Intent đã khởi động Activity này
        Intent intent = getIntent();

        if (intent != null && intent.hasExtra("USER_DATA")) {

            User user = (User) intent.getSerializableExtra("USER_DATA");


            if (user != null) {

                binding.tvUsernameProfile.setText(user.getProfileName());
                binding.tvEmailValue.setText(user.getEmail());
                binding.tvPhoneValue.setText(user.getPhone());
            } else {

                Toast.makeText(this, "Lỗi: Không nhận được dữ liệu người dùng", Toast.LENGTH_SHORT).show();
            }
        } else {

            Toast.makeText(this, "Không có dữ liệu người dùng được truyền sang", Toast.LENGTH_SHORT).show();
        }
    }
}
