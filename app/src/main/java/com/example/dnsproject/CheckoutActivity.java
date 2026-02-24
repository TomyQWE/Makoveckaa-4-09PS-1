package com.example.dnsproject;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    private TextView btnBack, tvOrderTotal;
    private EditText etAddress, etPhone, etComment;
    private Button btnConfirmOrder;

    private int totalPrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Инициализация
        btnBack = findViewById(R.id.btnBack);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        etAddress = findViewById(R.id.etAddress);
        etPhone = findViewById(R.id.etPhone);
        etComment = findViewById(R.id.etComment);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);

        // Получаем сумму из Intent
        Intent intent = getIntent();
        totalPrice = intent.getIntExtra("total_price", 0);
        tvOrderTotal.setText(formatPrice(totalPrice) + " ₽");

        // Кнопка назад
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Кнопка подтверждения заказа
        btnConfirmOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndSubmitOrder();
            }
        });
    }

    private void validateAndSubmitOrder() {
        String address = etAddress.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String comment = etComment.getText().toString().trim();

        // Проверка обязательных полей
        if (TextUtils.isEmpty(address)) {
            etAddress.setError("Введите адрес доставки");
            etAddress.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            etPhone.setError("Введите номер телефона");
            etPhone.requestFocus();
            return;
        }

        if (phone.length() < 10) {
            etPhone.setError("Введите корректный номер телефона");
            etPhone.requestFocus();
            return;
        }

        // Если всё заполнено - показываем диалог подтверждения
        showOrderConfirmationDialog(address, phone, comment);
    }

    private void showOrderConfirmationDialog(String address, String phone, String comment) {
        String message = "Адрес: " + address + "\n" +
                "Телефон: " + phone + "\n" +
                (comment.isEmpty() ? "" : "Комментарий: " + comment + "\n") +
                "Сумма: " + formatPrice(totalPrice) + " ₽";

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Подтверждение заказа")
                .setMessage(message)
                .setPositiveButton("Подтвердить", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        processOrder();
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void processOrder() {
        // Показываем сообщение об успехе
        Toast.makeText(this, "Заказ успешно оформлен!", Toast.LENGTH_LONG).show();

        // Возвращаем результат в CartActivity
        Intent resultIntent = new Intent();
        resultIntent.putExtra("order_confirmed", true);
        setResult(RESULT_OK, resultIntent);

        // Закрываем CheckoutActivity
        finish();
    }

    private String formatPrice(int price) {
        return String.format("%,d", price).replace(',', ' ');
    }
}