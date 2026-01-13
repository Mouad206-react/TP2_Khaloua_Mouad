package com.example.dmn_java.ui;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dmn_java.model.Contact;
import com.example.dmn_java.data.Database;
import com.example.dmn_java.helpers.DatabaseHelper;
import com.example.dmn_java.R;

public class DetailActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Intent intent = getIntent();
        int position = intent.getIntExtra("position",-1);
        Contact contact = Database.contactList.get(position);

        TextView Id = findViewById(R.id.idContact);
        TextView name = findViewById(R.id.name);
        TextView phone = findViewById(R.id.phone);

        Id.setText("ID : "+ contact.getId());
        name.setText("Nom : "+contact.getName());
        phone.setText("Phone : "+contact.getPhone());


        Button deleteItem = findViewById(R.id.delete);
        deleteItem.setOnClickListener(v->{
            new AlertDialog.Builder(this)
                    .setTitle("Delete Contacts")
                    .setMessage("Are you sure to delete this contact")
                    .setPositiveButton("Delete",(d,w)->{
                        SQLiteDatabase db = DatabaseHelper.getInstance(this).getWritableDatabase();
                        db.execSQL("DELETE FROM contacts WHERE id = ?", new String[]{String.valueOf(contact.getId())});
                        db.close();
                        Database.contactList.remove(position);
                        finish();
                    })
                    .setNegativeButton("Cancel",null)
                    .show();
        });
        Button updateItem = findViewById(R.id.update);
        updateItem.setOnClickListener(v->{
            android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
            layout.setOrientation(android.widget.LinearLayout.VERTICAL);
            layout.setPadding(50, 40, 50, 10);

            final android.widget.EditText editName = new android.widget.EditText(this);
            editName.setHint("Nouveau Nom");
            editName.setText(contact.getName());

            final android.widget.EditText editPhone = new android.widget.EditText(this);
            editPhone.setHint("Nouveau Téléphone");
            editPhone.setText(contact.getPhone());

            layout.addView(editName);
            layout.addView(editPhone);

            new AlertDialog.Builder(this)
                    .setTitle("Update Contact")
                    .setMessage("Are you sure you want to change this contact")
                    .setView(layout)
                    .setPositiveButton("Update",(d,w)->{
                        String newName = editName.getText().toString().trim();
                        String newPhone = editPhone.getText().toString().trim();
                        SQLiteDatabase db = DatabaseHelper.getInstance(this).getWritableDatabase();
                        db.execSQL("UPDATE contacts SET nom = ?, phone = ? WHERE id = ?", new Object[]{
                                newName, newPhone, contact.getId()
                        });
                        db.close();

                        contact.setName(newName);
                        contact.setPhone(newPhone);

                        android.widget.Toast.makeText(this, "Updated!", android.widget.Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("cancel",null)
                    .show();

        });
    }
}