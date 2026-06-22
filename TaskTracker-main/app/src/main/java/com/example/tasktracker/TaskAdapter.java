package com.example.tasktracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> taskList;
    private OnTaskLongClickListener longClickListener; // ADD THIS for Assignment #2

    // ADD THIS interface for Assignment #2
    public interface OnTaskLongClickListener {
        void onTaskLongClick(int position);
    }

    public TaskAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    // ADD THIS setter for Assignment #2
    public void setOnTaskLongClickListener(OnTaskLongClickListener listener) {
        this.longClickListener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvItemTitle.setText(task.getTitle());
        holder.tvItemDesc.setText(task.getDescription());
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    // ADD THIS method to remove item from list for Assignment #2
    public void removeItem(int position) {
        taskList.remove(position);
        notifyItemRemoved(position);
    }

    public class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemTitle, tvItemDesc;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemTitle = itemView.findViewById(R.id.tvItemTitle);
            tvItemDesc = itemView.findViewById(R.id.tvItemDesc);

            // ADD THIS for Assignment #2 (Long click to delete)
            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION && longClickListener != null) {
                        longClickListener.onTaskLongClick(position);
                        return true;
                    }
                    return false;
                }
            });
        }
    }
}