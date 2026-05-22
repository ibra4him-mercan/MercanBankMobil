package com.example.mercanbankmobil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editMusteriNo, editSifre;
    Button btnGiris;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editMusteriNo = findViewById(R.id.editMusteriNo);
        editSifre = findViewById(R.id.editSifre);
        btnGiris = findViewById(R.id.btnGiris);

        btnGiris.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String musteriNo = editMusteriNo.getText().toString();
                String sifre = editSifre.getText().toString();

                if (musteriNo.equals("123") && sifre.equals("1234")) {
                    Toast.makeText(MainActivity.this, "Giriş Başarılı! Hoş geldiniz.", Toast.LENGTH_SHORT).show();

                    // İkinci ekrana geçiş kodu
                    Intent intent = new Intent(MainActivity.this, AnaPanelActivity.class);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(MainActivity.this, "Hatalı Müşteri No veya Şifre!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}