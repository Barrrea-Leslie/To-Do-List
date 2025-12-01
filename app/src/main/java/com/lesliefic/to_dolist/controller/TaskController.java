package com.lesliefic.to_dolist.controller;

import android.content.Context;
import android.util.Log;

import com.lesliefic.to_dolist.model.Task;
import com.lesliefic.to_dolist.model.TaskDao;
import com.lesliefic.to_dolist.model.TaskDataBase;

import java.util.List;

public class TaskController {

    private final TaskDao taskDao;

    public TaskController(Context context) {

        TaskDataBase database = TaskDataBase.getInstance(context);
        taskDao = database.taskDao();

    }

    //Create Task

    public boolean addTask(String title, String description, Boolean isCompleted){

        try{
            Task task = new Task();
            task.task_title = title;
            task.task_description = description;
            task.is_completed = isCompleted;
            taskDao.insert(task);

            Log.i("TASK_SAVE", "The task was created successfully" + task);
            return true;

        }
        catch (Exception e){
            Log.e("TASK_ERROR", e.getMessage());
            return false;
        }

    }


    //Get all task
    public List<Task> getAllTask(){
        return taskDao.getAllTasks();
    }

    //Update task
    public void updateBook(Task task){
        taskDao.update(task);
    }

    //Delete book
    public void deleteTask(Task task){
        taskDao.delete(task);
    }


}
