package com.example.myapplication;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ManageCoursesActivity extends AppCompatActivity {

    private EditText etCourseCode, etCourseName;
    private Button btnAddCourse;
    private ListView lvAdminCourses;
    private CourseRepository courseRepository;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> courseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_courses);

        etCourseCode = findViewById(R.id.etCourseCode);
        etCourseName = findViewById(R.id.etCourseName);
        btnAddCourse = findViewById(R.id.btnAddCourse);
        lvAdminCourses = findViewById(R.id.lvAdminCourses);

        courseRepository = new CourseRepository(this);

        // 1. Tải danh sách lần đầu
        loadCourseList();

        // 2. Xử lý khi bấm nút THÊM
        btnAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = etCourseCode.getText().toString().trim();
                String name = etCourseName.getText().toString().trim();

                if (code.isEmpty() || name.isEmpty()) {
                    Toast.makeText(ManageCoursesActivity.this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isAdded = courseRepository.addCourse(code, name);
                if (isAdded) {
                    Toast.makeText(ManageCoursesActivity.this, "Thêm khóa học thành công!", Toast.LENGTH_SHORT).show();
                    etCourseCode.setText("");
                    etCourseName.setText("");
                    loadCourseList(); // Cập nhật lại list
                } else {
                    Toast.makeText(ManageCoursesActivity.this, "Mã khóa học đã tồn tại!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 3. Bắt sự kiện chạm vào 1 môn học để SỬA / XÓA
        lvAdminCourses.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = courseList.get(position);

                // Tách chuỗi (Dạng chuẩn: "1 - INT311: Lập trình Android")
                String[] parts = selectedItem.split(" - ");
                int courseId = Integer.parseInt(parts[0]);

                String[] infoParts = parts[1].split(": ");
                String courseCode = infoParts[0];
                String courseName = infoParts[1];

                // Hiện Popup chọn thao tác
                showOptionsDialog(courseId, courseCode, courseName);
            }
        });
    }

    private void loadCourseList() {
        courseList = courseRepository.getAllCourses();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, courseList);
        lvAdminCourses.setAdapter(adapter);
    }

    // --- Hàm hiển thị Popup chọn Sửa hoặc Xóa ---
    private void showOptionsDialog(final int courseId, final String oldCode, final String oldName) {
        String[] options = {"Sửa khóa học", "Xóa khóa học"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chọn thao tác cho: " + oldCode);
        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    showEditDialog(courseId, oldCode, oldName);
                } else if (which == 1) {
                    showDeleteConfirmDialog(courseId, oldCode);
                }
            }
        });
        builder.show();
    }

    // --- Hàm hiển thị Popup SỬA ---
    private void showEditDialog(final int courseId, String oldCode, String oldName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Cập nhật khóa học");

        // Tạo khung nhập liệu (Layout) ngay bằng code Java
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText inputCode = new EditText(this);
        inputCode.setText(oldCode);
        layout.addView(inputCode);

        final EditText inputName = new EditText(this);
        inputName.setText(oldName);
        layout.addView(inputName);

        builder.setView(layout);

        builder.setPositiveButton("Lưu", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newCode = inputCode.getText().toString().trim();
                String newName = inputName.getText().toString().trim();

                if (!newCode.isEmpty() && !newName.isEmpty()) {
                    courseRepository.updateCourse(courseId, newCode, newName);
                    Toast.makeText(ManageCoursesActivity.this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
                    loadCourseList();
                } else {
                    Toast.makeText(ManageCoursesActivity.this, "Không được để trống!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    // --- Hàm hiển thị Popup Xác nhận XÓA ---
    private void showDeleteConfirmDialog(final int courseId, String courseCode) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Cảnh báo!");
        builder.setMessage("Bạn có chắc chắn muốn xóa môn " + courseCode + " không? Mọi sinh viên đã đăng ký môn này cũng sẽ bị hủy.");
        builder.setPositiveButton("Xóa ngay", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                courseRepository.deleteCourse(courseId);
                Toast.makeText(ManageCoursesActivity.this, "Đã xóa thành công", Toast.LENGTH_SHORT).show();
                loadCourseList();
            }
        });
        builder.setNegativeButton("Hủy", null);
        builder.show();
    }
}