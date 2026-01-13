package com.example.dmn_java.ui;


import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dmn_java.model.Contact;
import com.example.dmn_java.data.Database;
import com.example.dmn_java.helpers.DatabaseHelper;
import com.example.dmn_java.R;

public class Liste_contact extends AppCompatActivity {
    ArrayAdapter<Contact> contactAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_liste_contact);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView listView = findViewById(R.id.lvcont);

        SQLiteDatabase db = DatabaseHelper.getInstance(this).getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id ,nom, phone FROM contacts",null);
        if(cursor != null) {
            try {
                Database.contactList.clear();
                while(cursor.moveToNext()){
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                    String nom = cursor.getString(cursor.getColumnIndexOrThrow("nom"));
                    String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));
                    Database.contactList.add(new Contact(id, nom, phone));
                }
            } finally {
                cursor.close();
            }
        }

        contactAdapter = new ArrayAdapter<>(this, android.R.layout.simple_expandable_list_item_1 ,Database.contactList);
        listView.setAdapter(contactAdapter);


        listView.setOnItemClickListener((parent,view,position,id)->{
            Intent intent = new Intent(Liste_contact.this,DetailActivity.class);
            intent.putExtra("position",position);
            startActivity(intent);
            Toast.makeText(this,String.valueOf(position),Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        contactAdapter.notifyDataSetChanged();
    }
}