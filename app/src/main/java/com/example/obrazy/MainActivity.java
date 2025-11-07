package com.example.obrazy;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Pytanie> pytania = new ArrayList<>();
    private Button buttonTak;
    private Button buttonNie;
    private TextView textViewPytanie;
    private ImageView imageViewPytanie;
    private Button buttonPodpowiedz;
    private Button buttonNastepne;
    private int licznikPytania;

    @SuppressLint("MissingInflatedId")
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
        pytania.add(new Pytanie(R.drawable.f1f, "Czy ten tor to SPA", true,"Ten tor jest w belgii"));
        pytania.add(new Pytanie(R.drawable.f1, "Czy bolid na prowadzeniu to mercedes", false,"Ten bolid to nie mercedes ani red bull"));
        pytania.add(new Pytanie(R.drawable.rus, "Czy to jest George Russell", true,"Jest to kierowca mercedesa"));

        buttonNie = findViewById(R.id.buttonNie);
        buttonTak = findViewById(R.id.buttonTak);
        textViewPytanie = findViewById(R.id.textViewPytanie);
        imageViewPytanie = findViewById(R.id.imageViewPytanie);
        buttonNastepne = findViewById(R.id.buttonNastepne);

        wyswietlPytanie(0);
        buttonNastepne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                licznikPytania++;
                if(licznikPytania<pytania.size()) {
                    wyswietlPytanie(licznikPytania);
                }
            }
        });
        buttonTak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sprawdzOdpowiedz(licznikPytania,true);
            }
        });
        buttonNie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sprawdzOdpowiedz(licznikPytania,false);
            }
        });
    }

    private void wyswietlPytanie(int ktorePytanie) {
        textViewPytanie.setText(pytania.get(ktorePytanie).getTrescPytania());
        imageViewPytanie.setImageResource(pytania.get(ktorePytanie).getIdObrazka());
    }
private void sprawdzOdpowiedz(int ktorePytanie, boolean udzielonaOdpowiedz) {
        if(pytania.get(ktorePytanie).isOdpowiedzPoprawna() == udzielonaOdpowiedz) {
            pytania.get(ktorePytanie).setCzyUdzielonoPoprawnejOdpowiedzi(true);
            Toast.makeText(this, "Udzielono poprawną odpowiedz", Toast.LENGTH_SHORT).show();
        }
        else {
            pytania.get(ktorePytanie).setCzyUdzielonoPoprawnejOdpowiedzi(false);
            Toast.makeText(this, "Nie udzielono poprawnej odpowiedzi", Toast.LENGTH_SHORT).show();
        }
}




}