    package com.example.dmn_java.ui;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dmn_java.data.Database;
import com.example.dmn_java.helpers.DatabaseHelper;
import com.example.dmn_java.R;

    public class Form_contact extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_form_contact);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText name = findViewById(R.id.nom);
        EditText phone = findViewById(R.id.numeroTel);

        Button submit = findViewById(R.id.submit);
        submit.setOnClickListener(v->{
            String nom = name.getText().toString().trim();
            String tel = phone.getText().toString().trim();
            SQLiteDatabase db = DatabaseHelper.getInstance(this).getWritableDatabase();
            db.execSQL("INSERT INTO contacts(nom,phone) VALUES(?, ?)",new String[]{
                    nom, tel
            });
            Toast.makeText(this,"Bien Ajouté", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(Form_contact.this,ContactActivity.class);
            startActivity(intent);
        });


    }
}