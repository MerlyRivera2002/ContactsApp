package com.example.contactsapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "contacts.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "username TEXT," +
                        "password TEXT)"
        );

        db.execSQL(
                "CREATE TABLE contacts (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "fullname TEXT," +
                        "phone TEXT," +
                        "email TEXT," +
                        "company TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS contacts");
        onCreate(db);
    }

    // LOGIN
    public boolean insertUser(String user, String pass) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("username", user);
        v.put("password", pass);
        return db.insert("users", null, v) != -1;
    }

    public boolean validateUser(String user, String pass) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM users WHERE username=? AND password=?",
                new String[]{user, pass}
        );
        boolean ok = c.getCount() > 0;
        c.close();
        return ok;
    }

    // CONTACTOS
    public boolean insertContact(String n, String p, String e, String c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("fullname", n);
        v.put("phone", p);
        v.put("email", e);
        v.put("company", c);
        return db.insert("contacts", null, v) != -1;
    }

    public Cursor getAllContacts() {
        return getReadableDatabase()
                .rawQuery("SELECT * FROM contacts ORDER BY fullname", null);
    }

    public boolean deleteContact(int id) {
        return getWritableDatabase()
                .delete("contacts", "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    public boolean updateContact(int id, String n, String p, String e, String c) {
        ContentValues v = new ContentValues();
        v.put("fullname", n);
        v.put("phone", p);
        v.put("email", e);
        v.put("company", c);
        return getWritableDatabase()
                .update("contacts", v, "id=?", new String[]{String.valueOf(id)}) > 0;
    }
}