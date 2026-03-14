package com.s670322.loancalculator;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SummaryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SummaryAdapter adapter;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        List<SummaryModel> data = dbHelper.getSummaryData();

        adapter = new SummaryAdapter(data);
        recyclerView.setAdapter(adapter);
    }
}