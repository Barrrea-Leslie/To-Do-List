package com.lesliefic.to_dolist;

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

import com.lesliefic.to_dolist.controller.TaskController;
import com.lesliefic.to_dolist.model.Task;

public class UpdateTask extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText upTitle, upDescription;
        Button btnCancel, btnUpdate;
        int taskId;

        upTitle = findViewById(R.id.upTitle);
        upDescription = findViewById(R.id.upDescrption);
        btnCancel = findViewById(R.id.btnCancelUp);
        btnUpdate = findViewById(R.id.btnUpdate);


        Intent intent = getIntent();
        taskId = intent.getIntExtra("task_id", -1);
        String title = intent.getStringExtra("task_title");
        String description = intent.getStringExtra("task_description");

        upTitle.setText(title);
        upDescription.setText(description);

        btnCancel.setOnClickListener(v -> {
            finish();
        });

        btnUpdate.setOnClickListener(v -> {
            Task task = new Task();
            task.id = taskId;
            task.task_title = upTitle.getText().toString();
            task.task_description = upDescription.getText().toString();
            task.is_completed = false;

            TaskController taskController = new TaskController(UpdateTask.this);
            taskController.updateBook(task);

            Toast.makeText(this, "Se actualizo la tarea correctamente", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(UpdateTask.this, HomeActivity.class));
            finish();
        });


    }
}