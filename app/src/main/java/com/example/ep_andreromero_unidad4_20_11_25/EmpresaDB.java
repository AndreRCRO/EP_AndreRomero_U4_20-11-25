package com.example.ep_andreromero_unidad4_20_11_25;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class EmpresaDB extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "empresa.db";
    public static final String TABLE_NAME = "empresa_save";

    public EmpresaDB(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME +
                " (id TEXT PRIMARY KEY, nombre TEXT, telefonos TEXT, domicilio TEXT, observaciones TEXT, Contacto TEXT, Abreviatura TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}
