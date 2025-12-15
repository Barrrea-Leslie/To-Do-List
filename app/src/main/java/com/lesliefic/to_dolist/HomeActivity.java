package com.lesliefic.to_dolist;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.lesliefic.to_dolist.controller.TaskController;
import com.lesliefic.to_dolist.model.Task;
import com.lesliefic.to_dolist.view.OnTaskClickListener;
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



        taskAdapter = new TaskAdapter(new OnTaskClickListener() {
            @Override
            public void onClick(int position) {
                Task task = taskAdapter.getTaskAt(position);
            }

            @SuppressLint("SetTextI18n")
            @Override
            public void onLongClick(int position) {
                Task task = taskAdapter.getTaskAt(position);
                //Toast.makeText(HomeActivity.this, "LongClick" + task.task_title, Toast.LENGTH_SHORT).show();

                View dialogView = getLayoutInflater().inflate(R.layout.modal_option_task, null);

                AlertDialog dialog = new AlertDialog.Builder(HomeActivity.this)
                        .setView(dialogView)
                        .create();

                TextView mdTaskTitle = dialogView.findViewById(R.id.mdTaskTitle);
                mdTaskTitle.setText("Tarea: " + task.task_title);

                //Boton eliminar tarea
                Button btnDelete = dialogView.findViewById(R.id.btnDeleteTask);

                btnDelete.setOnClickListener(v -> {
                    taskController.deleteTask(task);
                    taskAdapter.setData(taskController.getAllTask());
                    Toast.makeText(HomeActivity.this, "Se elimino la tarea", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                });

                //Boton actualizar tarea

                Button btnUpdate = dialogView.findViewById(R.id.btnUpdateTask);

                //dirigir a la pagina de actualizar y mnadar los datos de las tareas a esa actividada
                btnUpdate.setOnClickListener(v -> {
                    Intent intent = new Intent(HomeActivity.this, UpdateTask.class);
                    intent.putExtra("task_id", task.id);
                    intent.putExtra("task_title", task.task_title);
                    intent.putExtra("task_description", task.task_description);
                    dialog.dismiss();
                    startActivity(intent);
                });

                dialog.show();

            }
        });


        recyclerViewTask.setAdapter(taskAdapter);

        taskController = new TaskController(this);
        List<Task> tasks = taskController.getAllTask();
        taskAdapter.setData(tasks);

        FloatingActionButton btnAddTask;
        ImageButton btnHistory;

        btnAddTask = findViewById(R.id.btnAddTask);
        btnHistory = findViewById(R.id.btnHistory);

        btnAddTask.setOnClickListener(v -> {
            startActivity(new Intent(this, AddBookActivity.class));
        });

        btnHistory.setOnClickListener(v -> {
            startActivity(new Intent(this, HistoryMain.class));
        });


    }

    //Actualizar despues de actualizar una tarea
    @Override
    protected void onResume() {
        super.onResume();
        taskAdapter.setData(taskController.getAllTask());
    }
}