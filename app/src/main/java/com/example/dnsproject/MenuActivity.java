package com.example.dnsproject;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private TextView btnCart, btnExit;
    private TextView categoryLaptops, categoryPhones, categoryTablets;
    private TextView tvSectionTitle;

    // Элементы для трех товаров
    private TextView product1Icon, product1Name, product1Price;
    private TextView product2Icon, product2Name, product2Price;
    private TextView product3Icon, product3Name, product3Price;

    // Кнопки для товаров
    private Button btnAdd1, btnAdd2, btnAdd3;

    // Кнопки для популярных товаров
    private Button btnPopular1, btnPopular2;
    private TextView popular1Name, popular1Price, popular2Name, popular2Price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Инициализация
        btnCart = findViewById(R.id.btnCart);
        btnExit = findViewById(R.id.btnExit); // Новая кнопка выхода
        tvSectionTitle = findViewById(R.id.tvSectionTitle);

        categoryLaptops = findViewById(R.id.categoryLaptops);
        categoryPhones = findViewById(R.id.categoryPhones);
        categoryTablets = findViewById(R.id.categoryTablets);

        // Товары
        product1Icon = findViewById(R.id.product1Icon);
        product1Name = findViewById(R.id.product1Name);
        product1Price = findViewById(R.id.product1Price);

        product2Icon = findViewById(R.id.product2Icon);
        product2Name = findViewById(R.id.product2Name);
        product2Price = findViewById(R.id.product2Price);

        product3Icon = findViewById(R.id.product3Icon);
        product3Name = findViewById(R.id.product3Name);
        product3Price = findViewById(R.id.product3Price);

        // Кнопки товаров
        btnAdd1 = findViewById(R.id.btnAdd1);
        btnAdd2 = findViewById(R.id.btnAdd2);
        btnAdd3 = findViewById(R.id.btnAdd3);

        // Популярные товары
        btnPopular1 = findViewById(R.id.btnPopular1);
        btnPopular2 = findViewById(R.id.btnPopular2);
        popular1Name = findViewById(R.id.popular1Name);
        popular1Price = findViewById(R.id.popular1Price);
        popular2Name = findViewById(R.id.popular2Name);
        popular2Price = findViewById(R.id.popular2Price);

        // Кнопка ВЫХОД
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, MainActivity.class);
                startActivity(intent);
                finish();

            }
        });

        // Кнопка КОРЗИНА
        btnCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, CartActivity.class);

                // Передаем данные о текущих товарах
                intent.putExtra("laptop_name", product1Name.getText().toString());
                intent.putExtra("laptop_price", product1Price.getText().toString());
                intent.putExtra("phone_name", product2Name.getText().toString());
                intent.putExtra("phone_price", product2Price.getText().toString());
                intent.putExtra("tablet_name", product3Name.getText().toString());
                intent.putExtra("tablet_price", product3Price.getText().toString());

                startActivity(intent);
            }
        });

        // Популярные товары
        btnPopular1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MenuActivity.this, popular1Name.getText() + " добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });

        btnPopular2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MenuActivity.this, popular2Name.getText() + " добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });

        // Кнопки товаров
        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MenuActivity.this, product1Name.getText() + " добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });

        btnAdd2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MenuActivity.this, product2Name.getText() + " добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });

        btnAdd3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MenuActivity.this, product3Name.getText() + " добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });

        // Категории
        categoryLaptops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvSectionTitle.setText("Ноутбуки");
                showLaptops();
                highlightCategory(categoryLaptops);
            }
        });

        categoryPhones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvSectionTitle.setText("Смартфоны");
                showPhones();
                highlightCategory(categoryPhones);
            }
        });

        categoryTablets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvSectionTitle.setText("Планшеты");
                showTablets();
                highlightCategory(categoryTablets);
            }
        });

        // Показываем планшеты по умолчанию
        showTablets();
        highlightCategory(categoryTablets);
    }

    private void showLaptops() {
        product1Icon.setText("💻");
        product1Name.setText("Ноутбук Pro");
        product1Price.setText("79 990 ₽");

        product2Icon.setText("💻");
        product2Name.setText("Ноутбук Air");
        product2Price.setText("59 990 ₽");

        product3Icon.setText("💻");
        product3Name.setText("Ноутбук Gaming");
        product3Price.setText("89 990 ₽");

        popular1Name.setText("Ноутбук Ultra");
        popular1Price.setText("69 990 ₽");
        popular2Name.setText("Ноутбук Pro Max");
        popular2Price.setText("99 990 ₽");
    }

    private void showPhones() {
        product1Icon.setText("📱");
        product1Name.setText("Смартфон X1");
        product1Price.setText("29 990 ₽");

        product2Icon.setText("📱");
        product2Name.setText("Смартфон X2");
        product2Price.setText("34 990 ₽");

        product3Icon.setText("📱");
        product3Name.setText("Смартфон X3");
        product3Price.setText("39 990 ₽");

        popular1Name.setText("Смартфон X4");
        popular1Price.setText("44 990 ₽");
        popular2Name.setText("Смартфон X5");
        popular2Price.setText("49 990 ₽");
    }

    private void showTablets() {
        product1Icon.setText("📟");
        product1Name.setText("Планшет Pad");
        product1Price.setText("24 990 ₽");

        product2Icon.setText("📟");
        product2Name.setText("Планшет Pro");
        product2Price.setText("32 990 ₽");

        product3Icon.setText("📟");
        product3Name.setText("Планшет Lite");
        product3Price.setText("19 990 ₽");

        popular1Name.setText("Планшет Max");
        popular1Price.setText("37 990 ₽");
        popular2Name.setText("Планшет Mini");
        popular2Price.setText("14 990 ₽");
    }

    private void highlightCategory(TextView selected) {
        categoryLaptops.setBackgroundResource(R.drawable.category_background);
        categoryPhones.setBackgroundResource(R.drawable.category_background);
        categoryTablets.setBackgroundResource(R.drawable.category_background);
        categoryLaptops.setTextColor(0xFFFF6B00);
        categoryPhones.setTextColor(0xFFFF6B00);
        categoryTablets.setTextColor(0xFFFF6B00);

        selected.setBackgroundResource(R.drawable.category_selected_background);
        selected.setTextColor(0xFFFFFFFF);
    }

    private void showExitDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Выход");
        builder.setMessage("Вы действительно хотите выйти?");

        builder.setPositiveButton("Да", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finishAffinity(); // Закрывает все активности
            }
        });

        builder.setNegativeButton("Нет", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss(); // Просто закрывает диалог
            }
        });

        builder.show();
    }
}