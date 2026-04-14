package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class UserRepository {

    private final DatabaseHelper dbHelper;

    public UserRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean registerUser(String username, String password, String role) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_USERNAME, username);
        values.put(DatabaseHelper.COLUMN_PASSWORD, password);
        values.put(DatabaseHelper.COLUMN_ROLE, role);
        long result = db.insert(DatabaseHelper.TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    public String loginUser(String username, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] columns = {DatabaseHelper.COLUMN_ROLE};
        String selection = DatabaseHelper.COLUMN_USERNAME + "=? AND " + DatabaseHelper.COLUMN_PASSWORD + "=?";
        String[] selectionArgs = {username, password};
        Cursor cursor = db.query(DatabaseHelper.TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        String role = null;
        if (cursor.moveToFirst()) {
            int roleIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_ROLE);
            if (roleIndex != -1) {
                role = cursor.getString(roleIndex);
            }
        }
        cursor.close();
        db.close();
        return role;
    }

    // HÀM MỚI 1: Cập nhật thông tin cá nhân
    public boolean updateProfile(String username, String fullname, String email, String phone) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_FULLNAME, fullname);
        values.put(DatabaseHelper.COLUMN_EMAIL, email);
        values.put(DatabaseHelper.COLUMN_PHONE, phone);

        int result = db.update(DatabaseHelper.TABLE_USERS, values, DatabaseHelper.COLUMN_USERNAME + "=?", new String[]{username});
        db.close();
        return result > 0;
    }

    // HÀM MỚI 2: Lấy thông tin cá nhân để hiển thị
    public String[] getProfile(String username) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] columns = {DatabaseHelper.COLUMN_FULLNAME, DatabaseHelper.COLUMN_EMAIL, DatabaseHelper.COLUMN_PHONE};
        Cursor cursor = db.query(DatabaseHelper.TABLE_USERS, columns, DatabaseHelper.COLUMN_USERNAME + "=?", new String[]{username}, null, null, null);

        String[] profile = new String[3]; // Chứa fullname, email, phone
        if (cursor.moveToFirst()) {
            profile[0] = cursor.getString(0); // fullname
            profile[1] = cursor.getString(1); // email
            profile[2] = cursor.getString(2); // phone
        }
        cursor.close();
        db.close();
        return profile;
    }
}