package com.lesliefic.to_dolist.view;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lesliefic.to_dolist.R;
import com.lesliefic.to_dolist.model.History;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter <HistoryAdapter.HistoryViewHolder> {

    private final List<History> historyList = new ArrayList<>();

    public void setData(List<History> histories){
        historyList.clear();
        if (histories != null){
            historyList.addAll(histories);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryAdapter.HistoryViewHolder holder, int position) {

        History history = historyList.get(position);

        holder.tvDescription.setText(history.action);
        holder.tvTitleTask.setText(history.details);

        Log.d("HISTORY_DATE", "Fecha: " + history.created_at);

        long timestampMillis  = history.created_at * 1000L;
        Date date = new Date(timestampMillis);

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        holder.tvDate.setText(format.format(date));
    }

    public static class HistoryViewHolder extends RecyclerView.ViewHolder{

        TextView tvDescription, tvTitleTask, tvDate;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvTitleTask = itemView.findViewById(R.id.tvTitleTask);
            tvDate = itemView.findViewById(R.id.tvDate);
        }

    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

}
