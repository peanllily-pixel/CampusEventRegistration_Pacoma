package com.example.campus_registration_event_pacoma;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;

import android.widget.EditText;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint);

        int space = Math.round(16 * getResources().getDisplayMetrics().density);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()

                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left + space, bars.top + space,

                    bars.right + space, bars.bottom + space);

            return insets;

        });

        EditText nameInput = findViewById(R.id.nameInput);
        Button registerButton = findViewById(R.id.registerButton);
        TextView statusText = findViewById(R.id.statusText);
        registerButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString().trim();

            if (name.isEmpty()) {
                nameInput.setError(getString(R.string.name_required));
                statusText.setText("");

                return;

            }
            nameInput.setError(null);
            statusText.setText(getString(R.string.registration_success, name));


        });
    }
}