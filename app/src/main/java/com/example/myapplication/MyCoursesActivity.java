package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MyCoursesActivity extends AppCompatActivity {

    private ListView lvMyCourses;
    private CourseRepository courseRepository;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_courses);

        lvMyCourses = findViewById(R.id.lvMyCourses);
        courseRepository = new CourseRepository(this);

        // Lấy tên đăng nhập hiện tại
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        currentUsername = prefs.getString("username", "");

        // Kéo dữ liệu từ Database lên
        ArrayList<String> myCourseList = courseRepository.getEnrolledCourses(currentUsername);

        // Đổ vào ListView
        if (myCourseList.isEmpty()) {
            myCourseList.add("Bạn chưa đăng ký môn học nào.");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, myCourseList);
        lvMyCourses.setAdapter(adapter);
    }
}