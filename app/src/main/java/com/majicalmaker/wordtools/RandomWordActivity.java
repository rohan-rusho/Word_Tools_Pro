package com.majicalmaker.wordtools;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class RandomWordActivity extends AppCompatActivity {

    private TextView resultWord;
    private Button btnGenerate, btnCopy, btnShare, btnReset;
    private View resultCard;

    private final String[] words = {
            "apple", "banana", "cat", "dog", "elephant",
            "forest", "green", "honey", "ice", "jungle",
            "kite", "lamp", "mountain", "night", "orange",
            "pencil", "queen", "river", "star", "tree",
            "umbrella", "violin", "wolf", "xylophone", "yacht", "zebra"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random_word);

        resultWord = findViewById(R.id.textRandomWordOutput);
        btnGenerate = findViewById(R.id.btnGenerateRandomWord);
        btnCopy = findViewById(R.id.btnCopyRandomWord);
        btnShare = findViewById(R.id.btnShareRandomWord);
        btnReset = findViewById(R.id.btnResetRandomWord);
        resultCard = findViewById(R.id.cardRandomWordOutput);

        btnGenerate.setOnClickListener(v -> {
            String word = getRandomWord();
            resultWord.setText("Word: " + word);
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String res = resultWord.getText().toString();
            copyToClipboard(res);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            String res = resultWord.getText().toString();
            shareText(res);
        });

        btnReset.setOnClickListener(v -> {
            resultWord.setText("");
            resultCard.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    private String getRandomWord() {
        Random random = new Random();
        return words[random.nextInt(words.length)];
    }

    private void copyToClipboard(String text) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("randomWord", text);
        clipboard.setPrimaryClip(clip);
    }

    private void shareText(String text) {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(share, "Share Result"));
    }
}