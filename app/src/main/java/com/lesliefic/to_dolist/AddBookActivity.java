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
import com.lesliefic.to_dolist.model.TaskDataBase;

public class AddBookActivity extends AppCompatActivity {

    private EditText etTitle, etDescription;
    private Button btnCreate, btnCancel;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initView();

        btnCreate.setOnClickListener(v -> {

            String title = etTitle.getText().toString();
            String description = etDescription.getText().toString();
            Boolean completed = false;

            if (title.isEmpty()){
                Toast.makeText(this, "The title field is needed", Toast.LENGTH_SHORT).show();
                return;
            }

            saveTask(title, description, completed);


        });

        btnCancel.setOnClickListener(v -> {

            startActivity(new Intent(this, HomeActivity.class));

        });
    }

    private void saveTask(String title, String description, Boolean isCompleted){
        TaskController taskController = new TaskController(this);
        boolean result = taskController.addTask(title, description, isCompleted);

        if (result){
            Toast.makeText(this, "El libro se almaceno correctamente", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, HomeActivity.class));
        }
        else{
            Toast.makeText(this, "No fue posible almacenar los datos del libro", Toast.LENGTH_SHORT).show();
        }


    }

    private void initView(){
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnCreate = findViewById(R.id.btnCreate);
        btnCancel = findViewById(R.id.btnCancel);
    }
}