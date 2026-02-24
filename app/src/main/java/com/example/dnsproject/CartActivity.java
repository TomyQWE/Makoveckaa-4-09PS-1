package com.example.dnsproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    private static final int CHECKOUT_REQUEST_CODE = 100; // Код для запроса оформления заказа

    private TextView btnBack;
    private Button btnCheckout;
    private TextView tvTotalPrice;

    // Ноутбук
    private TextView cartItemLaptopName, cartItemLaptopPrice, cartItemLaptopQuantity;
    private Button btnRemoveLaptop, btnAddLaptop;

    // Смартфон
    private TextView cartItemPhoneName, cartItemPhonePrice, cartItemPhoneQuantity;
    private Button btnRemovePhone, btnAddPhone;

    // Планшет
    private TextView cartItemTabletName, cartItemTabletPrice, cartItemTabletQuantity;
    private Button btnRemoveTablet, btnAddTablet;

    private int laptopQty = 1, phoneQty = 2, tabletQty = 1;
    private int laptopPrice = 79990, phonePrice = 29990, tabletPrice = 24990;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Инициализация
        btnBack = findViewById(R.id.btnBack);
        btnCheckout = findViewById(R.id.btnCheckout);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);

        // Ноутбук
        cartItemLaptopName = findViewById(R.id.cartItemLaptopName);
        cartItemLaptopPrice = findViewById(R.id.cartItemLaptopPrice);
        cartItemLaptopQuantity = findViewById(R.id.cartItemLaptopQuantity);
        btnRemoveLaptop = findViewById(R.id.btnRemoveLaptop);
        btnAddLaptop = findViewById(R.id.btnAddLaptop);

        // Смартфон
        cartItemPhoneName = findViewById(R.id.cartItemPhoneName);
        cartItemPhonePrice = findViewById(R.id.cartItemPhonePrice);
        cartItemPhoneQuantity = findViewById(R.id.cartItemPhoneQuantity);
        btnRemovePhone = findViewById(R.id.btnRemovePhone);
        btnAddPhone = findViewById(R.id.btnAddPhone);

        // Планшет
        cartItemTabletName = findViewById(R.id.cartItemTabletName);
        cartItemTabletPrice = findViewById(R.id.cartItemTabletPrice);
        cartItemTabletQuantity = findViewById(R.id.cartItemTabletQuantity);
        btnRemoveTablet = findViewById(R.id.btnRemoveTablet);
        btnAddTablet = findViewById(R.id.btnAddTablet);

        // Получаем данные из Intent
        Intent intent = getIntent();
        if (intent != null) {
            String laptopName = intent.getStringExtra("laptop_name");
            String laptopPriceStr = intent.getStringExtra("laptop_price");
            String phoneName = intent.getStringExtra("phone_name");
            String phonePriceStr = intent.getStringExtra("phone_price");
            String tabletName = intent.getStringExtra("tablet_name");
            String tabletPriceStr = intent.getStringExtra("tablet_price");

            if (laptopName != null) cartItemLaptopName.setText(laptopName);
            if (laptopPriceStr != null) {
                cartItemLaptopPrice.setText(laptopPriceStr);
                laptopPrice = extractPrice(laptopPriceStr);
            }
            if (phoneName != null) cartItemPhoneName.setText(phoneName);
            if (phonePriceStr != null) {
                cartItemPhonePrice.setText(phonePriceStr);
                phonePrice = extractPrice(phonePriceStr);
            }
            if (tabletName != null) cartItemTabletName.setText(tabletName);
            if (tabletPriceStr != null) {
                cartItemTabletPrice.setText(tabletPriceStr);
                tabletPrice = extractPrice(tabletPriceStr);
            }
        }

        updateTotalPrice();

        // Кнопка назад
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Ноутбук
        btnRemoveLaptop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (laptopQty > 0) {
                    laptopQty--;
                    cartItemLaptopQuantity.setText(String.valueOf(laptopQty));
                    updateTotalPrice();
                    if (laptopQty == 0) {
                        Toast.makeText(CartActivity.this, "Ноутбук удален из корзины", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        btnAddLaptop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                laptopQty++;
                cartItemLaptopQuantity.setText(String.valueOf(laptopQty));
                updateTotalPrice();
            }
        });

        // Смартфон
        btnRemovePhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (phoneQty > 0) {
                    phoneQty--;
                    cartItemPhoneQuantity.setText(String.valueOf(phoneQty));
                    updateTotalPrice();
                    if (phoneQty == 0) {
                        Toast.makeText(CartActivity.this, "Смартфон удален из корзины", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        btnAddPhone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                phoneQty++;
                cartItemPhoneQuantity.setText(String.valueOf(phoneQty));
                updateTotalPrice();
            }
        });

        // Планшет
        btnRemoveTablet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tabletQty > 0) {
                    tabletQty--;
                    cartItemTabletQuantity.setText(String.valueOf(tabletQty));
                    updateTotalPrice();
                    if (tabletQty == 0) {
                        Toast.makeText(CartActivity.this, "Планшет удален из корзины", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        btnAddTablet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tabletQty++;
                cartItemTabletQuantity.setText(String.valueOf(tabletQty));
                updateTotalPrice();
            }
        });

        // Кнопка оформить заказ - ИСПРАВЛЕНО!
        btnCheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Проверяем, есть ли товары в корзине
                if (laptopQty == 0 && phoneQty == 0 && tabletQty == 0) {
                    Toast.makeText(CartActivity.this, "Корзина пуста", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Переходим к оформлению заказа
                Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                int total = (laptopPrice * laptopQty) + (phonePrice * phoneQty) + (tabletPrice * tabletQty);
                intent.putExtra("total_price", total);
                startActivityForResult(intent, CHECKOUT_REQUEST_CODE);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CHECKOUT_REQUEST_CODE && resultCode == RESULT_OK) {
            // Очищаем корзину
            clearCart();

            // Показываем сообщение
            Toast.makeText(this, "Спасибо за покупку!", Toast.LENGTH_LONG).show();

            // Возвращаемся в меню
            finish();
        }
    }

    private void updateTotalPrice() {
        int total = (laptopPrice * laptopQty) + (phonePrice * phoneQty) + (tabletPrice * tabletQty);
        tvTotalPrice.setText(formatPrice(total) + " ₽");
    }

    private int extractPrice(String priceStr) {
        return Integer.parseInt(priceStr.replaceAll("[^0-9]", ""));
    }

    private String formatPrice(int price) {
        return String.format("%,d", price).replace(',', ' ');
    }

    private void clearCart() {
        // Обнуляем количество
        laptopQty = 0;
        phoneQty = 0;
        tabletQty = 0;

        // Обновляем отображение
        cartItemLaptopQuantity.setText("0");
        cartItemPhoneQuantity.setText("0");
        cartItemTabletQuantity.setText("0");

        // Обновляем итог
        updateTotalPrice();
    }
}