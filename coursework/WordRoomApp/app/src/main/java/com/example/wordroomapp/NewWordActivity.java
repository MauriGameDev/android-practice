package com.example.wordroomapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NewWordActivity extends AppCompatActivity {

    public static final String EXTRA_REPLY =
            "com.example.wordroomapp.REPLY";

    private EditText mEditWordView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_new_word);

        mEditWordView = findViewById(R.id.edit_word);

        Button button = findViewById(R.id.button_save);

        button.setOnClickListener(view -> {

            String word = mEditWordView.getText()
                    .toString().trim();

            if (word.isEmpty()) {

                Toast.makeText(
                        this,
                        R.string.empty_not_saved,
                        Toast.LENGTH_SHORT).show();

            } else {

                Intent replyIntent = new Intent();

                replyIntent.putExtra(EXTRA_REPLY, word);

                setResult(Activity.RESULT_OK, replyIntent);

                finish();
            }
        });
    }
}