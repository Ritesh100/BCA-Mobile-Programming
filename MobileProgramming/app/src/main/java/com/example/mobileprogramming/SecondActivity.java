package com.example.mobileprogramming;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private Button btnSendBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvDisplay = findViewById(R.id.tvDisplay);
        btnSendBack = findViewById(R.id.btnSendBack);

        // Receive data from MainActivity
        String username = getIntent().getStringExtra("username");
        int age = getIntent().getIntExtra("age", 0);

        tvDisplay.setText("Name: " + username + "\nAge: " + age);

        // Send result back to MainActivity
        btnSendBack.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("result_message",  username + age + " successfully!");
            setResult(RESULT_OK, resultIntent); // Send result back
            finish(); // Close this activity
        });
    }
}
