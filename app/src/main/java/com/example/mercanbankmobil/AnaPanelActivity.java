package com.example.mercanbankmobil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AnaPanelActivity extends AppCompatActivity {

    Button btnParaTransferi, btnKrediKarti, btnCikis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ana_panel);

        // Butonları tasarımdaki ID'leri ile eşleştiriyoruz
        btnParaTransferi = findViewById(R.id.btnParaTransferi);
        btnKrediKarti = findViewById(R.id.btnKrediKarti);
        btnCikis = findViewById(R.id.btnCikis);

        // Para Transferi butonuna tıklanınca
        btnParaTransferi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AnaPanelActivity.this, "Para Transferi menüsü şu an bakımda.", Toast.LENGTH_SHORT).show();
            }
        });

        // Kredi Kartı butonuna tıklanınca
        btnKrediKarti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AnaPanelActivity.this, "Kredi kartı dönem içi hareketleri yüklenemedi.", Toast.LENGTH_SHORT).show();
            }
        });

        // Güvenli Çıkış butonuna tıklanınca (Giriş ekranına geri atar)
        btnCikis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AnaPanelActivity.this, "Güvenli çıkış yapıldı.", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(AnaPanelActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Bu ekranı kapatır
            }
        });
    }
}