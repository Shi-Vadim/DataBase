package com.example.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "products.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_CATEGORIES = "categories";
    private static final String TABLE_PRODUCTS = "products";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_CATEGORY_NAME = "name";
    private static final String COLUMN_PRODUCT_NAME = "name";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_CATEGORY_ID = "category_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createCategoriesTable = "CREATE TABLE " + TABLE_CATEGORIES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CATEGORY_NAME + " TEXT)";
        db.execSQL(createCategoriesTable);

        String createProductsTable = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_PRODUCT_NAME + " TEXT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_PRICE + " REAL, " +
                COLUMN_CATEGORY_ID + " INTEGER)";
        db.execSQL(createProductsTable);

        insertTestData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        onCreate(db);
    }

    private void insertTestData(SQLiteDatabase db) {
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_CATEGORY_NAME, "Еда");
        long foodId = db.insert(TABLE_CATEGORIES, null, cv);

        cv.put(COLUMN_CATEGORY_NAME, "Одежда");
        long clothesId = db.insert(TABLE_CATEGORIES, null, cv);

        cv.put(COLUMN_CATEGORY_NAME, "Игрушки");
        long toysId = db.insert(TABLE_CATEGORIES, null, cv);

        insertProducts(db, foodId, clothesId, toysId);
    }

    private void insertProducts(SQLiteDatabase db, long foodId, long clothesId, long toysId) {
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_PRODUCT_NAME, "Яблоки");
        cv.put(COLUMN_DESCRIPTION, "Свежие яблоки");
        cv.put(COLUMN_PRICE, 150.0);
        cv.put(COLUMN_CATEGORY_ID, foodId);
        db.insert(TABLE_PRODUCTS, null, cv);

        cv.put(COLUMN_PRODUCT_NAME, "Хлеб");
        cv.put(COLUMN_DESCRIPTION, "Белый хлеб");
        cv.put(COLUMN_PRICE, 50.0);
        cv.put(COLUMN_CATEGORY_ID, foodId);
        db.insert(TABLE_PRODUCTS, null, cv);

        cv.put(COLUMN_PRODUCT_NAME, "Футболка");
        cv.put(COLUMN_DESCRIPTION, "Хлопковая футболка");
        cv.put(COLUMN_PRICE, 500.0);
        cv.put(COLUMN_CATEGORY_ID, clothesId);
        db.insert(TABLE_PRODUCTS, null, cv);

        cv.put(COLUMN_PRODUCT_NAME, "Джинсы");
        cv.put(COLUMN_DESCRIPTION, "Синие джинсы");
        cv.put(COLUMN_PRICE, 2000.0);
        cv.put(COLUMN_CATEGORY_ID, clothesId);
        db.insert(TABLE_PRODUCTS, null, cv);

        cv.put(COLUMN_PRODUCT_NAME, "Конструктор");
        cv.put(COLUMN_DESCRIPTION, "Пластиковый конструктор");
        cv.put(COLUMN_PRICE, 1500.0);
        cv.put(COLUMN_CATEGORY_ID, toysId);
        db.insert(TABLE_PRODUCTS, null, cv);

        cv.put(COLUMN_PRODUCT_NAME, "Мяч");
        cv.put(COLUMN_DESCRIPTION, "Футбольный мяч");
        cv.put(COLUMN_PRICE, 800.0);
        cv.put(COLUMN_CATEGORY_ID, toysId);
        db.insert(TABLE_PRODUCTS, null, cv);
    }

    public ArrayList<Product> getProductsByCategory(String categoryName) {
        ArrayList<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT p." + COLUMN_PRODUCT_NAME + ", p." + COLUMN_DESCRIPTION +
                ", p." + COLUMN_PRICE + " FROM " + TABLE_PRODUCTS + " p " +
                "INNER JOIN " + TABLE_CATEGORIES + " c ON p." + COLUMN_CATEGORY_ID +
                " = c." + COLUMN_ID + " WHERE c." + COLUMN_CATEGORY_NAME + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{categoryName});

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                String description = cursor.getString(1);
                double price = cursor.getDouble(2);
                products.add(new Product(name, description, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return products;
    }
}