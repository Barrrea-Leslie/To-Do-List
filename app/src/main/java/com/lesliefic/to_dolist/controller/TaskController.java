package com.lesliefic.to_dolist.controller;

import android.content.Context;
import android.util.Log;

import com.lesliefic.to_dolist.model.History;
import com.lesliefic.to_dolist.model.HistoryDao;
import com.lesliefic.to_dolist.model.Task;
import com.lesliefic.to_dolist.model.TaskDao;
import com.lesliefic.to_dolist.model.TaskDataBase;

import java.util.List;

public class TaskController {

    private final TaskDao taskDao;
    private final HistoryDao historyDao;

    public TaskController(Context context) {

        TaskDataBase database = TaskDataBase.getInstance(context);
        taskDao = database.taskDao();
        historyDao = database.historyDao();

    }

    //Create Task

    public boolean addTask(String title, String description, Boolean isCompleted){

        try{
            Task task = new Task();
            task.task_title = title;
            task.task_description = description;
            task.is_completed = isCompleted;
            taskDao.insert(task);

            //Guardar en el historial

            History history = new History();
            history.action = "insert_task";
            history.details = title;
            history.created_at = System.currentTimeMillis() / 1000L;
            historyDao.insert(history);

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

        History history = new History();
        history.action = "update_task";
        history.details = task.task_title;
        history.created_at = System.currentTimeMillis() / 1000L;
        historyDao.insert(history);
    }

    //Delete book
    public void deleteTask(Task task){

        taskDao.delete(task);

        History history = new History();
        history.action = "delete_task";
        history.details = task.task_title;
        history.created_at = System.currentTimeMillis() / 1000L;
        historyDao.insert(history);
    }


}
