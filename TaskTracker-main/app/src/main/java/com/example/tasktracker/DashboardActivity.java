package com.example.tasktracker;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dbHelper = new DatabaseHelper(this);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        EditText etTaskTitle = findViewById(R.id.etTaskTitle);
        EditText etTaskDesc = findViewById(R.id.etTaskDesc);
        Button btnSaveTask = findViewById(R.id.btnSaveTask);
        Button btnViewTasks = findViewById(R.id.btnViewTasks);
        Button btnLogout = findViewById(R.id.btnLogout); // ADD THIS for Assignment #1

        // Display welcome message with username from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        String username = sharedPreferences.getString("USERNAME", "Student");
        tvWelcome.setText("Welcome back, " + username + "!");

        // Save Task button
        btnSaveTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etTaskTitle.getText().toString().trim();
                String desc = etTaskDesc.getText().toString().trim();

                if (!title.isEmpty() && !desc.isEmpty()) {
                    long status = dbHelper.addTask(title, desc);
                    if (status > -1) {
                        Toast.makeText(DashboardActivity.this, "Task Saved!", Toast.LENGTH_SHORT).show();
                        etTaskTitle.setText("");
                        etTaskDesc.setText("");
                    } else {
                        Toast.makeText(DashboardActivity.this, "Error saving task", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(DashboardActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // View Tasks button
        btnViewTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ViewTasksActivity.class));
            }
        });

        // ADD THIS for Assignment #1 (Logout functionality)
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear(); // Clear all SharedPreferences data
                editor.apply();

                Toast.makeText(DashboardActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}