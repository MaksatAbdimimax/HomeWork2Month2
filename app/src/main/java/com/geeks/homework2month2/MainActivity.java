package com.geeks.homework2month2;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText editText = findViewById(R.id.edit_text1);
        EditText editText2 = findViewById(R.id.edit_text2);
        Button button = findViewById(R.id.button);
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(charSequence.length() > 0 ) {
                    button.setBackgroundColor(Color.rgb(255,165,0));
                } else {
                    button.setBackgroundColor(Color.GRAY);

                }
            }
        });

        editText2.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(charSequence.length() > 0 ) {
                    button.setBackgroundColor(Color.rgb(255,165,0));
                } else {
                    button.setBackgroundColor(Color.GRAY);

                }
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = editText.getText().toString().trim();
                String text2 = editText2.getText().toString().trim();
                if (text.equals("admin") && text2.equals("admin")) {
                    editText.setVisibility(View.GONE);
                    editText2.setVisibility(View.GONE);
                    button.setVisibility(View.GONE);
                Snackbar.make(view, "Вы успешно зарегистрировались", Snackbar.LENGTH_LONG)
                        .show();
                } else {Snackbar.make(view, "Неправильный логин и пароль", Snackbar.LENGTH_LONG)
                        .show();
                }

            }
        });


    }
}