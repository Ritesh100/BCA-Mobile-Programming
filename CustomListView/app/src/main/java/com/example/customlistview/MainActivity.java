package com.example.customlistview;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    ListView customListView;

    String[] languageNames = {"Java", "Kotlin", "Python", "C++", "Dart", "Swift", "JavaScript", "PHP", "Ruby", "Go", "Rust", "C"};
    int[] languageImages = {
            R.drawable.icon1,
            R.drawable.icon1,
            R.drawable.icon1,
            R.drawable.ic_launcher_background,
            R.drawable.ic_launcher_foreground,
            R.drawable.icon1,
            R.drawable.icon1,
            R.drawable.icon1,
            R.drawable.icon1,
            R.drawable.ic_launcher_background,
            R.drawable.ic_launcher_foreground,
            R.drawable.icon1
    };

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        customListView = findViewById(R.id.customListView);

        CustomAdapter adapter = new CustomAdapter(this, languageNames, languageImages);
        customListView.setAdapter(adapter);
    }
}
