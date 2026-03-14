package com.s670322.loancalculator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "LoanApp.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NAME = "name";

    private static final String TABLE_LOANS = "loans";
    private static final String COL_LOAN_ID = "loan_id";
    private static final String COL_LOAN_USER_ID = "user_id";
    private static final String COL_PRINCIPAL = "principal";
    private static final String COL_DURATION = "duration";
    private static final String COL_RATE = "rate";
    private static final String COL_INTEREST = "interest";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableUsers = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT)";
        db.execSQL(createTableUsers);

        String createTableLoans = "CREATE TABLE " + TABLE_LOANS + " (" +
                COL_LOAN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_LOAN_USER_ID + " INTEGER, " +
                COL_PRINCIPAL + " REAL, " +
                COL_DURATION + " INTEGER, " +
                COL_RATE + " REAL, " +
                COL_INTEREST + " REAL)";
        db.execSQL(createTableLoans);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOANS);
        onCreate(db);
    }

    public long insertUser(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, name);
        return db.insert(TABLE_USERS, null, values);
    }

    public long insertLoan(long userId, double principal, int duration, double rate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_LOAN_USER_ID, userId);
        values.put(COL_PRINCIPAL, principal);
        values.put(COL_DURATION, duration);
        values.put(COL_RATE, rate);
        values.put(COL_INTEREST, 0.0);
        return db.insert(TABLE_LOANS, null, values);
    }

    public void updateCalculatedInterest(long loanId, double interest) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_INTEREST, interest);
        db.update(TABLE_LOANS, values, COL_LOAN_ID + " = ?", new String[]{String.valueOf(loanId)});
    }

    public Cursor getLoanById(long loanId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_LOANS + " WHERE " + COL_LOAN_ID + " = ?", new String[]{String.valueOf(loanId)});
    }

    public List<SummaryModel> getSummaryData() {
        List<SummaryModel> summaryList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT u." + COL_USER_NAME + ", l." + COL_PRINCIPAL + ", l." + COL_DURATION + ", l." + COL_RATE + ", l." + COL_INTEREST +
                " FROM " + TABLE_USERS + " u INNER JOIN " + TABLE_LOANS + " l ON u." + COL_USER_ID + " = l." + COL_LOAN_USER_ID;
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                summaryList.add(new SummaryModel(
                        cursor.getString(0),
                        cursor.getDouble(1),
                        cursor.getInt(2),
                        cursor.getDouble(3),
                        cursor.getDouble(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return summaryList;
    }
}