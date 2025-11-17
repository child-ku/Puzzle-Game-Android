package com.example.hcia2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class GameRecordDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "game_records.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_GAME_RECORDS = "game_records";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_TIMESTAMP = "timestamp";
    public static final String COLUMN_DIFFICULTY = "difficulty";
    public static final String COLUMN_TIME_USED = "time_used";
    public static final String COLUMN_STEPS = "steps";
    public static final String COLUMN_SCORE = "score";
    public static final String COLUMN_RESULT = "result";

    private static final String CREATE_TABLE_GAME_RECORDS = "CREATE TABLE " + TABLE_GAME_RECORDS + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_TIMESTAMP + " INTEGER NOT NULL, " +
            COLUMN_DIFFICULTY + " INTEGER NOT NULL, " +
            COLUMN_TIME_USED + " INTEGER NOT NULL, " +
            COLUMN_STEPS + " INTEGER NOT NULL, " +
            COLUMN_SCORE + " INTEGER NOT NULL, " +
            COLUMN_RESULT + " TEXT NOT NULL" +
            ");";

    public GameRecordDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_GAME_RECORDS);
        Log.d("GameRecordDatabase", "Database table created");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GAME_RECORDS);
        onCreate(db);
        Log.d("GameRecordDatabase", "Database table upgraded");
    }

    public void insertGameRecord(GameRecord record) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TIMESTAMP, record.getTimestamp());
        values.put(COLUMN_DIFFICULTY, record.getDifficulty());
        values.put(COLUMN_TIME_USED, record.getTimeUsed());
        values.put(COLUMN_STEPS, record.getSteps());
        values.put(COLUMN_SCORE, record.getScore());
        values.put(COLUMN_RESULT, record.getResult());
        long id = db.insert(TABLE_GAME_RECORDS, null, values);
        Log.d("GameRecordDatabase", "Game record inserted with id: " + id);
        db.close();
    }

    public List<GameRecord> getAllGameRecords() {
        List<GameRecord> records = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_GAME_RECORDS + " ORDER BY " + COLUMN_TIMESTAMP + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor.moveToFirst()) {
            do {
                GameRecord record = new GameRecord();
                record.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                record.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP)));
                record.setDifficulty(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY)));
                record.setTimeUsed(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TIME_USED)));
                record.setSteps(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_STEPS)));
                record.setScore(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE)));
                record.setResult(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULT)));
                records.add(record);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return records;
    }

    public GameRecord getGameRecordById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selectQuery = "SELECT * FROM " + TABLE_GAME_RECORDS + " WHERE " + COLUMN_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(id)});
        GameRecord record = null;
        if (cursor.moveToFirst()) {
            record = new GameRecord();
            record.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            record.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP)));
            record.setDifficulty(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY)));
            record.setTimeUsed(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TIME_USED)));
            record.setSteps(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_STEPS)));
            record.setScore(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE)));
            record.setResult(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULT)));
        }
        cursor.close();
        db.close();
        return record;
    }

    public void deleteAllGameRecords() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_GAME_RECORDS, null, null);
        db.close();
        Log.d("GameRecordDatabase", "All game records deleted");
    }
}