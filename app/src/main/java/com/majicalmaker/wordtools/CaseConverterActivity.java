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

public class CaseConverterActivity extends AppCompatActivity {

    private EditText inputText;
    private TextView resultUpper, resultLower, resultTitle;
    private Button btnConvert, btnCopy, btnShare, btnReset;
    private View resultCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_case_converter);

        inputText = findViewById(R.id.inputTextCase);
        resultUpper = findViewById(R.id.textResultUpper);
        resultLower = findViewById(R.id.textResultLower);
        resultTitle = findViewById(R.id.textResultTitle);

        btnConvert = findViewById(R.id.btnConvertCase);
        btnCopy = findViewById(R.id.btnCopyCase);
        btnShare = findViewById(R.id.btnShareCase);
        btnReset = findViewById(R.id.btnResetCase);
        resultCard = findViewById(R.id.resultCardCaseConverter);

        btnConvert.setOnClickListener(v -> {
            String text = inputText.getText().toString();
            if (TextUtils.isEmpty(text)) {
                Toast.makeText(this, "Please enter text", Toast.LENGTH_SHORT).show();
                return;
            }
            resultUpper.setText("UPPER: " + text.toUpperCase());
            resultLower.setText("lower: " + text.toLowerCase());
            resultTitle.setText("Title: " + toTitleCase(text));

            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String res = resultUpper.getText() + "\n" + resultLower.getText() + "\n" + resultTitle.getText();
            copyToClipboard(res);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            String res = resultUpper.getText() + "\n" + resultLower.getText() + "\n" + resultTitle.getText();
            shareText(res);
        });

        btnReset.setOnClickListener(v -> {
            inputText.setText("");
            resultCard.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    private String toTitleCase(String input) {
        StringBuilder titleCase = new StringBuilder();
        boolean nextTitle = true;
        for (char c : input.toCharArray()) {
            if (Character.isSpaceChar(c)) {
                titleCase.append(c);
                nextTitle = true;
            } else if (nextTitle) {
                titleCase.append(Character.toTitleCase(c));
                nextTitle = false;
            } else {
                titleCase.append(Character.toLowerCase(c));
            }
        }
        return titleCase.toString();
    }

    private void copyToClipboard(String text) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("caseConverted", text);
        clipboard.setPrimaryClip(clip);
    }

    private void shareText(String text) {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(share, "Share Result"));
    }
}