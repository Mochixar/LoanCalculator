package com.s670322.loancalculator;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoanActivity extends AppCompatActivity {

    EditText etPrincipal, etDuration, etRate, etCalculatedInterest;
    Button btnSubmit, btnFinish;
    DatabaseHelper dbHelper;
    long userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan);

        dbHelper = new DatabaseHelper(this);
        userId = getIntent().getLongExtra("USER_ID", -1);

        etPrincipal = findViewById(R.id.etPrincipal);
        etDuration = findViewById(R.id.etDuration);
        etRate = findViewById(R.id.etRate);
        etCalculatedInterest = findViewById(R.id.etCalculatedInterest);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnFinish = findViewById(R.id.btnFinish);

        btnSubmit.setOnClickListener(v -> {
            double principal = Double.parseDouble(etPrincipal.getText().toString());
            int duration = Integer.parseInt(etDuration.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString());

            long loanId = dbHelper.insertLoan(userId, principal, duration, rate);

            Cursor cursor = dbHelper.getLoanById(loanId);
            if (cursor != null && cursor.moveToFirst()) {
                double dbPrincipal = cursor.getDouble(cursor.getColumnIndexOrThrow("principal"));
                int dbDuration = cursor.getInt(cursor.getColumnIndexOrThrow("duration"));
                double dbRate = cursor.getDouble(cursor.getColumnIndexOrThrow("rate"));

                double interest = (dbPrincipal * dbRate * dbDuration) / 100.0;

                dbHelper.updateCalculatedInterest(loanId, interest);

                etCalculatedInterest.setText(String.valueOf(interest));
                cursor.close();
            }
        });

        btnFinish.setOnClickListener(v -> {
            Intent intent = new Intent(LoanActivity.this, SummaryActivity.class);
            startActivity(intent);
            finish();
        });
    }
}