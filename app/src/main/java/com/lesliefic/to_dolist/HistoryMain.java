package com.lesliefic.to_dolist;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lesliefic.to_dolist.model.TaskDataBase;
import com.lesliefic.to_dolist.view.HistoryAdapter;

public class HistoryMain extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_history);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView optionAll, optionCreate, optionUpdate, optionDelete;
        String optionList = "all";

        optionAll = findViewById(R.id.optionAll);
        optionCreate = findViewById(R.id.optionCreate);
        optionUpdate = findViewById(R.id.optionUpdate);
        optionDelete = findViewById(R.id.optionDelete);


        RecyclerView recyclerView = findViewById(R.id.recyclerHistory);
        HistoryAdapter adapter = new HistoryAdapter();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        TaskDataBase db = TaskDataBase.getInstance(this);
        adapter.setData(db.historyDao().getAllHistory());


        optionAll.setOnClickListener(v -> {
            adapter.setData(db.historyDao().getAllHistory());

            optionAll.setBackgroundResource(R.drawable.option_selected);
            optionCreate.setBackgroundResource(R.drawable.option_unselected);
            optionUpdate.setBackgroundResource(R.drawable.option_unselected);
            optionDelete.setBackgroundResource(R.drawable.option_unselected);
        });
        optionCreate.setOnClickListener(v -> {
            adapter.setData(db.historyDao().getAllHistoryByAction("insert_task"));

            optionAll.setBackgroundResource(R.drawable.option_unselected);
            optionCreate.setBackgroundResource(R.drawable.option_selected);
            optionUpdate.setBackgroundResource(R.drawable.option_unselected);
            optionDelete.setBackgroundResource(R.drawable.option_unselected);
        });
        optionUpdate.setOnClickListener(v -> {
            adapter.setData(db.historyDao().getAllHistoryByAction("update_task"));

            optionAll.setBackgroundResource(R.drawable.option_unselected);
            optionCreate.setBackgroundResource(R.drawable.option_unselected);
            optionUpdate.setBackgroundResource(R.drawable.option_selected);
            optionDelete.setBackgroundResource(R.drawable.option_unselected);
        });
        optionDelete.setOnClickListener(v -> {
            adapter.setData(db.historyDao().getAllHistoryByAction("delete_task"));
            optionAll.setBackgroundResource(R.drawable.option_unselected);
            optionCreate.setBackgroundResource(R.drawable.option_unselected);
            optionUpdate.setBackgroundResource(R.drawable.option_unselected);
            optionDelete.setBackgroundResource(R.drawable.option_selected);
        });

    }
}