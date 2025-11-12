package com.majicalmaker.wordtools;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        findViewById(R.id.cardCaseConverter).setOnClickListener(v ->
                startActivity(new Intent(this, CaseConverterActivity.class))
        );
        findViewById(R.id.cardWordCount).setOnClickListener(v ->
                startActivity(new Intent(this, WordCounterActivity.class))
        );
        findViewById(R.id.cardRandomWord).setOnClickListener(v ->
                startActivity(new Intent(this, RandomWordActivity.class))
        );
        findViewById(R.id.cardVowelFinder).setOnClickListener(v ->
                startActivity(new Intent(this, VowelFinderActivity.class))
        );
    }
}