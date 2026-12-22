package com.example.activiycycle;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_NAME = "name";
    private static final String KEY_AGE = "age";
    private static final String KEY_AGREED = "agreed";

    private EditText nameInput;
    private SeekBar ageSeek;
    private TextView ageLabel;
    private CheckBox agreeCheck;
    private Button resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        ageSeek = findViewById(R.id.ageSeek);
        ageLabel = findViewById(R.id.ageLabel);
        agreeCheck = findViewById(R.id.agreeCheck);
        resetButton = findViewById(R.id.resetButton);

        ageSeek.setMax(100);
        ageSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ageLabel.setText("Возраст: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        resetButton.setOnClickListener(v -> {
            nameInput.setText("");
            ageSeek.setProgress(0);
            agreeCheck.setChecked(false);
            Toast.makeText(MainActivity.this, "Форма сброшена", Toast.LENGTH_SHORT).show();
        });

        if (savedInstanceState != null) {
            nameInput.setText(savedInstanceState.getString(KEY_NAME));
            int age = savedInstanceState.getInt(KEY_AGE);
            ageSeek.setProgress(age);
            ageLabel.setText("Возраст: " + age);
            agreeCheck.setChecked(savedInstanceState.getBoolean(KEY_AGREED));
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_NAME, nameInput.getText().toString());
        outState.putInt(KEY_AGE, ageSeek.getProgress());
        outState.putBoolean(KEY_AGREED, agreeCheck.isChecked());
    }
}
