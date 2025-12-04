package com.example.mobileprogramming;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "ActivityLifecycle";
    private static final int REQUEST_CODE = 100; // Unique request ID

    private TextView tvStatus, tvResult;
    private Button sendbtn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);
        tvResult = findViewById(R.id.tvResult);
        sendbtn = findViewById(R.id.btn);

        sendbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Button Clicked", Toast.LENGTH_SHORT).show();

                // Create Intent and send data
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("username", "Ram Sharma");
                intent.putExtra("age", 22);

                // Start SecondActivity expecting a result
                startActivityForResult(intent, REQUEST_CODE);
            }
        });

        showMessage("onCreate");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Check if we got the right request and a successful result
        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String resultMessage = data.getStringExtra("result_message");
            tvResult.setText("Result from SecondActivity: " + resultMessage);
        } else {
            tvResult.setText("No result received");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        showMessage("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showMessage("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showMessage("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showMessage("onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showMessage("onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showMessage("onDestroy");
    }

    private void showMessage(String lifecycleEvent) {
        Toast.makeText(this, lifecycleEvent, Toast.LENGTH_SHORT).show();
        Log.d(TAG, lifecycleEvent);
        tvStatus.setText("Current State: " + lifecycleEvent);
    }
}

