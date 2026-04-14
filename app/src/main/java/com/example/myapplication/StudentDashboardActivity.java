package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentDashboardActivity extends AppCompatActivity {

    private Button btnMyProfile, btnRegisterCourse, btnMyCourses, btnLogoutStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // Ánh xạ View
        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnRegisterCourse = findViewById(R.id.btnRegisterCourse);
        btnMyCourses = findViewById(R.id.btnMyCourses);
        btnLogoutStudent = findViewById(R.id.btnLogoutStudent);

// Xử lý nút Hồ sơ cá nhân
        btnMyProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình Hồ sơ sinh viên
                Intent intent = new Intent(StudentDashboardActivity.this, StudentProfileActivity.class);
                startActivity(intent);
            }
        });

        // Xử lý nút Đăng ký Khóa học
        btnRegisterCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentDashboardActivity.this, CourseRegistrationActivity.class);
                startActivity(intent);
            }
        });

// Xử lý nút Khóa học của tôi
        btnMyCourses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentDashboardActivity.this, MyCoursesActivity.class);
                startActivity(intent);
            }
        });

        // Xử lý nút Đăng xuất
        btnLogoutStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentDashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}