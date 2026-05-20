package com.example.app0519;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity5 extends AppCompatActivity {
    BookDBHelper helper;
    EditText et1, et2, et3, et4, et5;
    SQLiteDatabase sqlDB;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);
        helper = new BookDBHelper(this);
        sqlDB = helper.getWritableDatabase();
        helper.onUpgrade(sqlDB,1,2);
        et1 = (EditText)findViewById(R.id.editText1);
        et2 = (EditText)findViewById(R.id.editText2);
        et3 = (EditText)findViewById(R.id.editText3);
        et4 = (EditText)findViewById(R.id.editText4);
        et5 = (EditText)findViewById(R.id.editText5);
    }
    public void mOnClick(View v){

        ContentValues row;
        int id = v.getId();
        if (id == R.id.btn1) {   //입력
            sqlDB = helper.getWritableDatabase();
            row = new ContentValues();
            //row.put("id", et1.getText().toString());
            row.put("name", et2.getText().toString());
            row.put("author", et3.getText().toString());
            row.put("price", Integer.valueOf(et4.getText().toString()));
            sqlDB.insert("book", null, row);
            sqlDB.close();
            et5.setText("레코드 입력 완료");
        } else if (id == R.id.btn2) {  //삭제
            sqlDB = helper.getWritableDatabase();
            //String sql = String.format("DELETE FROM book WHERE id = " + Integer.valueOf(et1.getText().toString()));
            sqlDB.delete("book", "id = ?", new String[]{et1.getText().toString()});
            sqlDB.close();
            et5.setText("레코드 삭제 완료");
        } else if (id == R.id.btn3) {   //수정
            sqlDB = helper.getWritableDatabase();
            row = new ContentValues();
            row.put("name", et2.getText().toString());
            row.put("author", et3.getText().toString());
            row.put("price", Integer.valueOf(et4.getText().toString()));
            sqlDB.update("book", row, "id = ?", new String[]{et1.getText().toString()});
            sqlDB.close();
            et5.setText("레코드 수정 완료");
        } else if (id == R.id.btn4) {
            sqlDB = helper.getWritableDatabase();
            Cursor cursor;
            cursor = sqlDB.rawQuery("SELECT name, author, price FROM book WHERE id =?", new String[]{et1.getText().toString()});
            String result = "";
            if (cursor.moveToNext()) {
                //result += cursor.getInt(1) + ":";
                result += cursor.getString(0) + ":";
                result += cursor.getString(1) + ":";
                result += cursor.getInt(2);
            }
            et5.setText(result);
            sqlDB.close();
        } else if (id == R.id.btn5) {
            Cursor cursor;
            sqlDB = helper.getWritableDatabase();
            //Cursor cursor;
            cursor = sqlDB.rawQuery("SELECT * FROM book", new String[]{});
            String list = "";
            while (cursor.moveToNext()) {
                list += cursor.getInt(0) + ":";
                list += cursor.getString(1) + ":";
                list += cursor.getString(2) + ":";
                list += cursor.getInt(3);
                list += "\n";
            }
            et5.setText(list);
            sqlDB.close();

        }   else if (id == R.id.button6) {
                Cursor cursor;
                sqlDB = helper.getWritableDatabase();
                cursor = sqlDB.rawQuery("SELECT * FROM book WHERE name = ?", new String[]{et2.getText().toString()});
                String list = "";
                while (cursor.moveToNext()) {
                    list += cursor.getInt(0) + ":";
                    list += cursor.getString(1) + ":";
                    list += cursor.getString(2) + ":";
                    list += cursor.getInt(3);
                    list += "\n";
                }
                et5.setText(list);
                sqlDB.close();

        }    else if (id == R.id.button7) {
                    Cursor cursor;
                    sqlDB = helper.getWritableDatabase();
                    cursor = sqlDB.rawQuery("SELECT * FROM book Where author = ?", new String[]{et3.getText().toString()});
                    String list = "";
                    while (cursor.moveToNext()) {
                        list += cursor.getInt(0) + ":";
                        list += cursor.getString(1) + ":";
                        list += cursor.getString(2) + ":";
                        list += cursor.getInt(3);
                        list += "\n";
                    }
                    et5.setText(list);
                    sqlDB.close();

        }
    }



    class BookDBHelper extends SQLiteOpenHelper {

        public BookDBHelper(Context context) {
            super(context, "book.db", null, 1);
            // TODO Auto-generated constructor stub
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            // TODO Auto-generated method stub
            db.execSQL("CREATE TABLE book (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, author TEXT, price INTEGER);");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            // TODO Auto-generated method stub
            db.execSQL("DROP TABLE IF EXISTS book");
            onCreate(db);

        }
    }
}
