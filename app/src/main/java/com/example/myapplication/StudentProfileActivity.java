package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentProfileActivity extends AppCompatActivity {

    private TextView tvWelcomeUser;
    private EditText etFullName, etEmail, etPhone;
    private Button btnSaveProfile;
    private UserRepository userRepository;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        userRepository = new UserRepository(this);

        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        // Lấy username đã lưu trong phiên đăng nhập (Session)
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        currentUsername = prefs.getString("username", "");

        tvWelcomeUser.setText("Mã sinh viên (Username): " + currentUsername);

        // Tải dữ liệu cũ lên (nếu có)
        loadProfileData();

        // Xử lý khi bấm nút Cập nhật
        btnSaveProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullname = etFullName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();

                boolean isUpdated = userRepository.updateProfile(currentUsername, fullname, email, phone);

                if (isUpdated) {
                    Toast.makeText(StudentProfileActivity.this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(StudentProfileActivity.this, "Lỗi khi cập nhật!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadProfileData() {
        String[] profile = userRepository.getProfile(currentUsername);
        if (profile != null) {
            if (profile[0] != null) etFullName.setText(profile[0]);
            if (profile[1] != null) etEmail.setText(profile[1]);
            if (profile[2] != null) etPhone.setText(profile[2]);
        }
    }
}