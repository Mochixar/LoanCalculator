package com.s670322.loancalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    Button btnNext, btnViewSummary;
    DatabaseHelper dbHelper;
    long currentUserId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        etName = findViewById(R.id.etName);
        btnNext = findViewById(R.id.btnNext);
        btnViewSummary = findViewById(R.id.btnViewSummary);

        btnNext.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (!name.isEmpty()) {
                currentUserId = dbHelper.insertUser(name);
                Intent intent = new Intent(MainActivity.this, LoanActivity.class);
                intent.putExtra("USER_ID", currentUserId);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            }
        });

        btnViewSummary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            startActivity(intent);
        });
    }
}