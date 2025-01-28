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

public class Login extends AppCompatActivity {
    private EditText phoneEditText;
    private Button buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        phoneEditText = findViewById(R.id.editTextPhoneLogin);
        buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setEnabled(false);
        phoneEditText.addTextChangedListener(inputWatcher);

        buttonLogin.setOnClickListener(v -> {
            String phoneNumber = phoneEditText.getText().toString().trim();

            if (!isValidPhoneNumber(phoneNumber)) {
                phoneEditText.setError("Некорректный номер телефона");
                phoneEditText.requestFocus();
            } else {
                Intent intent = new Intent(Login.this, MainScreen.class);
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
        String phoneNumber = phoneEditText.getText().toString().trim();
        boolean isPhoneValid = isValidPhoneNumber(phoneNumber);
        buttonLogin.setEnabled(isPhoneValid);
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        // Регулярное выражение для проверки номера телефона (10-13 цифр, опционально с +)
        String phonePattern = "^[+]?[0-9]{10,13}$";
        return !phoneNumber.isEmpty() && Pattern.matches(phonePattern, phoneNumber);
    }

}