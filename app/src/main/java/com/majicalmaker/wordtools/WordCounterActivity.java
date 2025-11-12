package com.majicalmaker.wordtools;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class WordCounterActivity extends AppCompatActivity {

    private EditText inputText;
    private TextView resultWord, resultChar;
    private Button btnCount, btnCopy, btnShare, btnReset;
    private View resultCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_word_counter);

        inputText = findViewById(R.id.inputTextWordCounter);
        resultWord = findViewById(R.id.textResultWordCount);
        resultChar = findViewById(R.id.textResultCharCount);

        btnCount = findViewById(R.id.btnCountWords);
        btnCopy = findViewById(R.id.btnCopyWordCount);
        btnShare = findViewById(R.id.btnShareWordCount);
        btnReset = findViewById(R.id.btnResetWordCount);
        resultCard = findViewById(R.id.resultCardWordCounter);

        btnCount.setOnClickListener(v -> {
            String text = inputText.getText().toString();
            if (TextUtils.isEmpty(text)) {
                Toast.makeText(this, "Please enter text", Toast.LENGTH_SHORT).show();
                return;
            }
            int wordCount = getWordCount(text);
            int charCount = text.length();
            resultWord.setText("Words: " + wordCount);
            resultChar.setText("Characters: " + charCount);
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String res = resultWord.getText() + "\n" + resultChar.getText();
            copyToClipboard(res);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            String res = resultWord.getText() + "\n" + resultChar.getText();
            shareText(res);
        });

        btnReset.setOnClickListener(v -> {
            inputText.setText("");
            resultCard.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    private int getWordCount(String input) {
        String trim = input.trim();
        if (trim.isEmpty()) return 0;
        return trim.split("\\s+").length;
    }

    private void copyToClipboard(String text) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("wordCount", text);
        clipboard.setPrimaryClip(clip);
    }

    private void shareText(String text) {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(share, "Share Result"));
    }
}