package com.example.tasktracker;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ViewTasksActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private List<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_tasks);

        dbHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerViewTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadTasks();
    }

    private void loadTasks() {
        taskList = dbHelper.getAllTasks();

        if (taskList.isEmpty()) {
            Toast.makeText(this, "No tasks found!", Toast.LENGTH_SHORT).show();
        } else {
            adapter = new TaskAdapter(taskList);
            recyclerView.setAdapter(adapter);

            // ADD THIS for Assignment #2 (Long click to delete with confirmation)
            adapter.setOnTaskLongClickListener(new TaskAdapter.OnTaskLongClickListener() {
                @Override
                public void onTaskLongClick(int position) {
                    Task taskToDelete = taskList.get(position);

                    new AlertDialog.Builder(ViewTasksActivity.this)
                            .setTitle("Delete Task")
                            .setMessage("Are you sure you want to delete \"" + taskToDelete.getTitle() + "\"?")
                            .setPositiveButton("Delete", (dialog, which) -> {
                                // Delete from database
                                dbHelper.deleteTask(taskToDelete.getId());
                                // Remove from RecyclerView
                                adapter.removeItem(position);
                                Toast.makeText(ViewTasksActivity.this, "Task deleted", Toast.LENGTH_SHORT).show();

                                // Show message if list is now empty
                                if (taskList.isEmpty()) {
                                    Toast.makeText(ViewTasksActivity.this, "No tasks remaining", Toast.LENGTH_SHORT).show();
                                }
                            })
                            .setNegativeButton("Cancel", null)
                            .show();
                }
            });
        }
    }

    // Refresh list when returning to this activity
    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }
}