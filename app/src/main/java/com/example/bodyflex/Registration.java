package com.example.bodyflex;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


import java.util.regex.Pattern;

public class Registration extends AppCompatActivity {
    private EditText emailEditText;
    private EditText phoneEditText;
    private Button registerButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);

        emailEditText = findViewById(R.id.emailEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        registerButton = findViewById(R.id.registerButton);


        registerButton.setEnabled(false);

        emailEditText.addTextChangedListener(inputWatcher);
        phoneEditText.addTextChangedListener(inputWatcher);

        registerButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String phoneNumber = phoneEditText.getText().toString().trim();

            if (!isValidEmail(email)) {
                emailEditText.setError("Некорректный email");
                emailEditText.requestFocus();
            } else if (!isValidPhoneNumber(phoneNumber)) {
                phoneEditText.setError("Некорректный номер телефона");
                phoneEditText.requestFocus();
            } else {
                Intent intent = new Intent(Registration.this, MainScreen.class);
                startActivity(intent);
                finish();
            }
        });
    }
    private final TextWatcher inputWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            // Не нужно реализовывать
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            validateInputFields(); // Проверка при изменении текста
        }

        @Override
        public void afterTextChanged(Editable s) {
            // Не нужно реализовывать
        }
    };

    private void validateInputFields() {
        String email = emailEditText.getText().toString().trim();
        String phoneNumber = phoneEditText.getText().toString().trim();

        // Проверяем, корректны ли данные
        boolean isEmailValid = isValidEmail(email);
        boolean isPhoneValid = isValidPhoneNumber(phoneNumber);

        // Активируем кнопку, если оба поля корректны
        registerButton.setEnabled(isEmailValid && isPhoneValid);
    }

    private boolean isValidEmail(String email) {
        // Регулярное выражение для проверки email
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        return !email.isEmpty() && Pattern.matches(emailPattern, email);
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        // Регулярное выражение для проверки номера телефона (10-13 цифр, опционально с +)
        String phonePattern = "^[+]?[0-9]{10,13}$";
        return !phoneNumber.isEmpty() && Pattern.matches(phonePattern, phoneNumber);
    }

    }
