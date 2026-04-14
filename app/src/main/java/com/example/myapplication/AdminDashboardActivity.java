package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    private Button btnManageCourses, btnManageStudents, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        btnManageCourses = findViewById(R.id.btnManageCourses);
        btnManageStudents = findViewById(R.id.btnManageStudents);
        btnLogout = findViewById(R.id.btnLogout);

// Nút Quản lý khóa học
        btnManageCourses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this, ManageCoursesActivity.class);
                startActivity(intent);
            }
        });

        // Nút Quản lý sinh viên
        btnManageStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AdminDashboardActivity.this, "Sắp tới: Mở màn hình Quản lý Sinh viên", Toast.LENGTH_SHORT).show();
            }
        });

        // Nút Đăng xuất
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển về màn hình đăng nhập và đóng Admin Dashboard
                Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
                // Xóa cờ lịch sử để user không bấm nút Back quay lại màn hình Admin được
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}