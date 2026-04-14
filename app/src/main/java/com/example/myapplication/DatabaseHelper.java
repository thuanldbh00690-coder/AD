package com.example.myapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "SimsDB.db";
    private static final int DATABASE_VERSION = 3; // Tăng lên 3 để tự động cập nhật bảng

    // 1. Bảng Users
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_ROLE = "role";
    public static final String COLUMN_FULLNAME = "fullname";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PHONE = "phone";

    // 2. Bảng Courses (Khóa học)
    public static final String TABLE_COURSES = "courses";
    public static final String COLUMN_COURSE_ID = "course_id";
    public static final String COLUMN_COURSE_CODE = "course_code";
    public static final String COLUMN_COURSE_NAME = "course_name";

    // 3. Bảng Enrollments (Lưu lịch sử đăng ký của sinh viên)
    public static final String TABLE_ENROLLMENTS = "enrollments";
    public static final String COLUMN_ENROLL_ID = "enroll_id";
    public static final String COLUMN_STUDENT_USERNAME = "student_username";
    public static final String COLUMN_ENROLLED_COURSE_ID = "enrolled_course_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng Users
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME + " TEXT UNIQUE NOT NULL, " +
                COLUMN_PASSWORD + " TEXT NOT NULL, " +
                COLUMN_ROLE + " TEXT NOT NULL, " +
                COLUMN_FULLNAME + " TEXT, " +
                COLUMN_EMAIL + " TEXT, " +
                COLUMN_PHONE + " TEXT);");

        // Tạo bảng Courses
        db.execSQL("CREATE TABLE " + TABLE_COURSES + " (" +
                COLUMN_COURSE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_COURSE_CODE + " TEXT UNIQUE NOT NULL, " +
                COLUMN_COURSE_NAME + " TEXT NOT NULL);");

        // Tạo bảng Enrollments
        db.execSQL("CREATE TABLE " + TABLE_ENROLLMENTS + " (" +
                COLUMN_ENROLL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_STUDENT_USERNAME + " TEXT NOT NULL, " +
                COLUMN_ENROLLED_COURSE_ID + " INTEGER NOT NULL);");

        // Thêm Admin mặc định
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" + COLUMN_USERNAME + ", " + COLUMN_PASSWORD + ", " + COLUMN_ROLE + ") VALUES ('admin', 'admin123', 'admin')");

        // Tạo sẵn 3 môn học mẫu để test
        db.execSQL("INSERT INTO " + TABLE_COURSES + " (" + COLUMN_COURSE_CODE + ", " + COLUMN_COURSE_NAME + ") VALUES ('INT311', 'Lập trình Android')");
        db.execSQL("INSERT INTO " + TABLE_COURSES + " (" + COLUMN_COURSE_CODE + ", " + COLUMN_COURSE_NAME + ") VALUES ('INT312', 'Bảo mật thông tin')");
        db.execSQL("INSERT INTO " + TABLE_COURSES + " (" + COLUMN_COURSE_CODE + ", " + COLUMN_COURSE_NAME + ") VALUES ('INT313', 'Thiết kế hệ thống')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ENROLLMENTS);
        onCreate(db);
    }
}