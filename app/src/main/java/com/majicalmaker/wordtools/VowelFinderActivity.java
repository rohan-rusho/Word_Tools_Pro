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

public class VowelFinderActivity extends AppCompatActivity {

    private EditText inputText;
    private TextView resultCount, resultVowels;
    private Button btnFind, btnCopy, btnShare, btnReset;
    private View resultCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vowel_finder);

        inputText = findViewById(R.id.inputTextVowelFinder);
        resultCount = findViewById(R.id.textResultVowelCount);
        resultVowels = findViewById(R.id.textResultVowels);

        btnFind = findViewById(R.id.btnFindVowels);
        btnCopy = findViewById(R.id.btnCopyVowel);
        btnShare = findViewById(R.id.btnShareVowel);
        btnReset = findViewById(R.id.btnResetVowel);
        resultCard = findViewById(R.id.resultCardVowelFinder);

        btnFind.setOnClickListener(v -> {
            String text = inputText.getText().toString();
            if (TextUtils.isEmpty(text)) {
                Toast.makeText(this, "Please enter text", Toast.LENGTH_SHORT).show();
                return;
            }
            int count = countVowels(text);
            String highlights = getVowels(text);
            resultCount.setText("Vowels: " + count);
            resultVowels.setText("Vowel Highlights: " + highlights);

            resultCard.setVisibility(View.VISIBLE);
            resultCount.setVisibility(View.VISIBLE);
            resultVowels.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String res = resultCount.getText() + "\n" + resultVowels.getText();
            copyToClipboard(res);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            String res = resultCount.getText() + "\n" + resultVowels.getText();
            shareText(res);
        });

        btnReset.setOnClickListener(v -> {
            inputText.setText("");
            resultCard.setVisibility(View.GONE);
            resultCount.setVisibility(View.GONE);
            resultVowels.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    private int countVowels(String input) {
        int count = 0;
        for (char c : input.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }

    private String getVowels(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if ("AEIOUaeiou".indexOf(c) != -1) sb.append(c).append(" ");
        }
        return sb.length() == 0 ? "-" : sb.toString().trim();
    }

    private void copyToClipboard(String text) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("vowelResult", text);
        clipboard.setPrimaryClip(clip);
    }

    private void shareText(String text) {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(share, "Share Result"));
    }
}