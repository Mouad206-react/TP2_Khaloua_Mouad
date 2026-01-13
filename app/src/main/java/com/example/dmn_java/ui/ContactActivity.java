package com.example.dmn_java.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dmn_java.R;

public class ContactActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        TextView welcome = findViewById(R.id.welcome);
        Intent intent = getIntent();
        String username = intent.getStringExtra("User");
        welcome.setText("welcome " + username);

        Button logOut = findViewById(R.id.logOut);
        logOut.setOnClickListener(v->{
            Intent logout = new Intent(ContactActivity.this,MainActivity.class);
            startActivity(logout);
            finish();
        });

        Button add = findViewById(R.id.addContact);
        add.setOnClickListener(v->{
            Intent addContact = new Intent(ContactActivity.this,Form_contact.class);
            startActivity(addContact);
        });

        Button display = findViewById(R.id.List);
        display.setOnClickListener(v->{
            Intent ListContact = new Intent(ContactActivity.this,Liste_contact.class);
           startActivity(ListContact);
        });




    }
}