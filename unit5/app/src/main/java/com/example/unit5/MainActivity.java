package com.example.unit5;


import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;

public class MainActivity extends AppCompatActivity implements FragmentA.OnCalcListener {

    FragmentB fragmentB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        // Add FragmentA
        ft.add(R.id.fragment_container_a, new FragmentA());

        // Add FragmentB
        fragmentB = new FragmentB(); //object
        ft.add(R.id.fragment_container_b, fragmentB);

        ft.commit();
    }

    // This is called by FragmentA when addition is done
    @Override
    public void onCalculateResult(int result) {
        fragmentB.updateResult(result);
    }
}
