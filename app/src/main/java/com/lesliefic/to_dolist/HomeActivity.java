package com.lesliefic.to_dolist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.lesliefic.to_dolist.controller.TaskController;
import com.lesliefic.to_dolist.model.Task;
import com.lesliefic.to_dolist.view.TaskAdapter;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private TaskAdapter taskAdapter;
    private TaskController taskController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        RecyclerView recyclerViewTask = findViewById(R.id.recyclerTask);
        recyclerViewTask.setLayoutManager(new LinearLayoutManager(this));

        taskAdapter = new TaskAdapter();
        recyclerViewTask.setAdapter(taskAdapter);

        taskController = new TaskController(this);
        List<Task> tasks = taskController.getAllTask();
        taskAdapter.setData(tasks);

        FloatingActionButton btnAddTask;

        btnAddTask = findViewById(R.id.btnAddTask);

        btnAddTask.setOnClickListener(v -> {
            startActivity(new Intent(this, AddBookActivity.class));
        });


    }
}