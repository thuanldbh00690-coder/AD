package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class CourseRegistrationActivity extends AppCompatActivity {

    private ListView lvCourses;
    private CourseRepository courseRepository;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_registration);

        lvCourses = findViewById(R.id.lvCourses);
        courseRepository = new CourseRepository(this);

        // Lấy mã sinh viên từ phiên đăng nhập
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        currentUsername = prefs.getString("username", "");

        // Tải danh sách khóa học từ Database
        ArrayList<String> courseList = courseRepository.getAllCourses();

        // Đổ danh sách lên giao diện bằng ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, courseList);
        lvCourses.setAdapter(adapter);

        // Bắt sự kiện khi sinh viên bấm chọn 1 môn học
        lvCourses.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Lấy chuỗi thông tin môn học vừa bấm
                String selectedItem = courseList.get(position);

                // Tách chuỗi để lấy ra Mã ID của khóa học (nằm trước dấu "-")
                int courseId = Integer.parseInt(selectedItem.split(" - ")[0]);

                // Thực hiện đăng ký
                boolean isEnrolled = courseRepository.enrollCourse(currentUsername, courseId);

                if (isEnrolled) {
                    Toast.makeText(CourseRegistrationActivity.this, "Đăng ký thành công: " + selectedItem, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(CourseRegistrationActivity.this, "Bạn đã đăng ký môn này rồi!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}