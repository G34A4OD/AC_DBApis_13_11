package com.example.ac_dbapis_13_11.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ac_dbapis_13_11.model.Character;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "favorites.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE favorites (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "image TEXT, " +
                "race TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS favorites");
        onCreate(db);
    }

    // INSERT
    public void addFavorite(Character c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id", c.getId());
        values.put("name", c.getName());
        values.put("image", c.getImage());
        values.put("race", c.getRace());
        db.insertWithOnConflict("favorites", null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    // SELECT ALL
    public List<Character> getAllFavorites() {
        List<Character> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM favorites", null);
        while (cursor.moveToNext()) {
            Character c = new Character();
            c.setId(cursor.getInt(0));
            c.setName(cursor.getString(1));
            c.setImage(cursor.getString(2));
            c.setRace(cursor.getString(3));
            list.add(c);
        }
        cursor.close();
        db.close();
        return list;
    }

    // DELETE BY ID
    public void deleteFavorite(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("favorites", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // SEARCH BY NAME OR ID
    public List<Character> searchFavorites(String query) {
        List<Character> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM favorites WHERE name LIKE ? OR id LIKE ?",
                new String[]{"%" + query + "%", "%" + query + "%"});

        while (cursor.moveToNext()) {
            Character c = new Character();
            c.setId(cursor.getInt(0));
            c.setName(cursor.getString(1));
            c.setImage(cursor.getString(2));
            c.setRace(cursor.getString(3));
            list.add(c);
        }
        cursor.close();
        db.close();
        return list;
    }
}
