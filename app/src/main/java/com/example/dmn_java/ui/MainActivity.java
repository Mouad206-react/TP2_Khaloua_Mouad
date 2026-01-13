package com.example.dmn_java.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dmn_java.model.Contact;
import com.example.dmn_java.data.Database;
import com.example.dmn_java.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button login = findViewById(R.id.login);
        login.setOnClickListener(v->{
            EditText user = findViewById(R.id.username);
            String username = user.getText().toString();
            Intent intent = new Intent(MainActivity.this,ContactActivity.class);
            intent.putExtra("User",username);
            startActivity(intent);
            Toast.makeText(this, "btn OK Clicked", Toast.LENGTH_LONG).show();
        });
    }
}