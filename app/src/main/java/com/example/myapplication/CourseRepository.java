package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;

public class CourseRepository {
    private final DatabaseHelper dbHelper;

    public CourseRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Hàm lấy tất cả danh sách môn học đang có
    public ArrayList<String> getAllCourses() {
        ArrayList<String> courseList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_COURSES, null);

        if (cursor.moveToFirst()) {
            do {
                int idIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_COURSE_ID);
                int codeIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_COURSE_CODE);
                int nameIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_COURSE_NAME);

                int id = cursor.getInt(idIndex);
                String code = cursor.getString(codeIndex);
                String name = cursor.getString(nameIndex);

                // Nối chuỗi để hiển thị đẹp trên giao diện: "1 - INT311: Lập trình Android"
                courseList.add(id + " - " + code + ": " + name);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return courseList;
    }

    // Hàm thực hiện đăng ký môn học
    public boolean enrollCourse(String username, int courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Kiểm tra xem sinh viên đã đăng ký môn này chưa (chống đăng ký trùng)
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_ENROLLMENTS +
                " WHERE " + DatabaseHelper.COLUMN_STUDENT_USERNAME + "=? AND " +
                DatabaseHelper.COLUMN_ENROLLED_COURSE_ID + "=?", new String[]{username, String.valueOf(courseId)});

        if (cursor.getCount() > 0) {
            cursor.close();
            db.close();
            return false; // Trả về false nếu đã đăng ký rồi
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_STUDENT_USERNAME, username);
        values.put(DatabaseHelper.COLUMN_ENROLLED_COURSE_ID, courseId);

        long result = db.insert(DatabaseHelper.TABLE_ENROLLMENTS, null, values);
        db.close();
        return result != -1;
    }
    // Hàm lấy danh sách các môn sinh viên đã đăng ký
    public ArrayList<String> getEnrolledCourses(String username) {
        ArrayList<String> courseList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // Câu lệnh INNER JOIN kết hợp 2 bảng
        String query = "SELECT c." + DatabaseHelper.COLUMN_COURSE_CODE + ", c." + DatabaseHelper.COLUMN_COURSE_NAME +
                " FROM " + DatabaseHelper.TABLE_COURSES + " c " +
                " INNER JOIN " + DatabaseHelper.TABLE_ENROLLMENTS + " e " +
                " ON c." + DatabaseHelper.COLUMN_COURSE_ID + " = e." + DatabaseHelper.COLUMN_ENROLLED_COURSE_ID +
                " WHERE e." + DatabaseHelper.COLUMN_STUDENT_USERNAME + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{username});

        if (cursor.moveToFirst()) {
            do {
                String code = cursor.getString(0);
                String name = cursor.getString(1);
                // Nối chuỗi để hiển thị đẹp trên giao diện
                courseList.add(code + " - " + name);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return courseList;
    }
    // Hàm thêm khóa học mới (Dành cho Admin)
    public boolean addCourse(String courseCode, String courseName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Kiểm tra xem mã môn học đã tồn tại chưa
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_COURSES +
                " WHERE " + DatabaseHelper.COLUMN_COURSE_CODE + "=?", new String[]{courseCode});
        if (cursor.getCount() > 0) {
            cursor.close();
            db.close();
            return false; // Mã môn đã tồn tại
        }
        cursor.close();

        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_COURSE_CODE, courseCode);
        values.put(DatabaseHelper.COLUMN_COURSE_NAME, courseName);

        long result = db.insert(DatabaseHelper.TABLE_COURSES, null, values);
        db.close();
        return result != -1;
    }
    // --- CHỨC NĂNG SỬA KHÓA HỌC ---
    public boolean updateCourse(int courseId, String newCode, String newName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_COURSE_CODE, newCode);
        values.put(DatabaseHelper.COLUMN_COURSE_NAME, newName);

        int result = db.update(DatabaseHelper.TABLE_COURSES, values, DatabaseHelper.COLUMN_COURSE_ID + "=?", new String[]{String.valueOf(courseId)});
        db.close();
        return result > 0;
    }

    // --- CHỨC NĂNG XÓA KHÓA HỌC ---
    public boolean deleteCourse(int courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Tuyệt chiêu: Phải xóa cả dữ liệu đăng ký của sinh viên liên quan đến môn này trước để tránh rác Database
        db.delete(DatabaseHelper.TABLE_ENROLLMENTS, DatabaseHelper.COLUMN_ENROLLED_COURSE_ID + "=?", new String[]{String.valueOf(courseId)});

        // Sau đó mới xóa môn học
        int result = db.delete(DatabaseHelper.TABLE_COURSES, DatabaseHelper.COLUMN_COURSE_ID + "=?", new String[]{String.valueOf(courseId)});
        db.close();
        return result > 0;
    }
}