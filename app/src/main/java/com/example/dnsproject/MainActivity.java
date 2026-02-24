package com.example.dnsproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Обработчик нажатия кнопки
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkCredentials();
            }
        });

    }
    private void checkCredentials() {
        // Получаем введенные данные
        String login = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Проверка на пустые поля
        if (login.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        // Проверка для диспетчера
        if (login.equals(UserInfo.Login) && password.equals(UserInfo.Password)) {
            // Успешная авторизация диспетчера
            Toast.makeText(this, "Авторизация успешна! Вы вошли", Toast.LENGTH_LONG).show();


            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            startActivity(intent);
            finish();

        } else {
            // Неправильные данные
            Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_LONG).show();
        }
    }
}
