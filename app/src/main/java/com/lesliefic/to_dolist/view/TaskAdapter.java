package com.lesliefic.to_dolist.view;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lesliefic.to_dolist.R;
import com.lesliefic.to_dolist.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter <TaskAdapter.TaskViewHolder> {

    private final List<Task> taskList = new ArrayList<>();

    public void setData(List<Task> tasks){
        taskList.clear();
        if (tasks != null){
            taskList.addAll(tasks);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task,parent, false);
        return new TaskViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.txtTitle.setText(task.task_title);
        holder.txtDescription.setText(task.task_description);


        if (task.is_completed != null && task.is_completed){
            holder.txtTitle.setPaintFlags(holder.txtTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.txtDescription.setPaintFlags(holder.txtDescription.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.itemContainer.setBackgroundResource(R.drawable.item_task_style_complete);

        }
        else {
            holder.txtTitle.setPaintFlags(holder.txtTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.txtDescription.setPaintFlags(holder.txtDescription.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.itemContainer.setBackgroundResource(R.drawable.item_task_style_normal);
        }

        holder.itemView.setOnClickListener(v -> {
            task.is_completed = !task.is_completed;
            notifyItemChanged(position);

            if (listener != null){
                listener.onClick(position);
            }
        });

    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    //Constructor para que reciba los eentos de touch

    private OnTaskClickListener listener;

    public TaskAdapter(OnTaskClickListener listener){
        this.listener = listener;
    }

    public Task getTaskAt(int position){
        return taskList.get(position);
    }


    public static class TaskViewHolder extends RecyclerView.ViewHolder{

        TextView txtTitle, txtDescription;
        LinearLayout itemContainer;


        public TaskViewHolder(@NonNull View itemView, OnTaskClickListener listener){
            super (itemView);
            txtTitle = itemView.findViewById(R.id.tvTitle);
            txtDescription = itemView.findViewById(R.id.tvDescription);

            itemContainer = itemView.findViewById(R.id.itemContainer);

            //Para el click normal
            itemView.setOnClickListener(v -> {

                if (listener != null){
                    listener.onClick(getAdapterPosition());
                }

            });

            //Para el click pulsado
            itemView.setOnLongClickListener(v -> {

                if (listener != null){
                    listener.onLongClick(getAdapterPosition());
                }
                return true;

            });


        }

    }
}
