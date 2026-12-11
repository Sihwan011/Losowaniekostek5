
package com.example.losowaniekostek;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText liczbaKostek;
    Button losuj, rosnaco, malejaco;
    GridLayout gridKostki;
    TextView wyniki;

    ArrayList<Integer> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        liczbaKostek = findViewById(R.id.editTextLiczbaKostek);
        losuj = findViewById(R.id.buttonLosuj);
        rosnaco = findViewById(R.id.buttonRosnaco);
        malejaco = findViewById(R.id.buttonMalejaco);
        gridKostki = findViewById(R.id.gridKostki);
        wyniki = findViewById(R.id.textViewWyniki);

        losuj.setOnClickListener(v -> losowanie());
        rosnaco.setOnClickListener(v -> sortowanieRosnaco());
        malejaco.setOnClickListener(v -> sortowanieMalejaco());
    }

    void losowanie() {

        int ile;

        try {
            ile = Integer.parseInt(liczbaKostek.getText().toString());
        } catch (Exception e) {
            Toast.makeText(this, "Podaj liczbę kostek!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ile < 1 || ile > 100) {
            Toast.makeText(this, "Podaj liczbę od 1 do 100!", Toast.LENGTH_SHORT).show();
            return;
        }

        lista.clear();

        Random random = new Random();

        for (int i = 0; i < ile; i++) {
            lista.add(random.nextInt(6) + 1);
        }

        wyswietl();
    }


    void wyswietl() {

        gridKostki.removeAllViews();

        gridKostki.setColumnCount(5);

        String tekst = "";

        for (int i = 0; i < lista.size(); i++) {

            int liczba = lista.get(i);

            TextView kostka = new TextView(this);

            kostka.setText(String.valueOf(liczba));
            kostka.setTextSize(25);
            kostka.setTextColor(Color.BLACK);
            kostka.setGravity(Gravity.CENTER);

            GridLayout.LayoutParams parametry =
                    new GridLayout.LayoutParams();

            parametry.width = 100;
            parametry.height = 65;
            parametry.setMargins(4, 4, 4, 4);

            gridKostki.addView(kostka, parametry);

            tekst += liczba;

            if (i < lista.size() - 1) {
                tekst += " - ";
            }
        }

        wyniki.setText(tekst);
    }


    void sortowanieRosnaco() {

        if (lista.isEmpty()) {
            Toast.makeText(this, "Najpierw losuj kostki!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (int i = 0; i < lista.size(); i++) {

            for (int j = 0; j < lista.size() - 1; j++) {

                if (lista.get(j) > lista.get(j + 1)) {

                    int pomoc = lista.get(j);

                    lista.set(j, lista.get(j + 1));

                    lista.set(j + 1, pomoc);
                }
            }
        }

        wyswietl();
    }

    void sortowanieMalejaco() {

        if (lista.isEmpty()) {
            Toast.makeText(this, "Najpierw losuj kostki!", Toast.LENGTH_SHORT).show();
            return;
        }

        for (int i = 0; i < lista.size(); i++) {

            for (int j = 0; j < lista.size() - 1; j++) {

                if (lista.get(j) < lista.get(j + 1)) {

                    int pomoc = lista.get(j);

                    lista.set(j, lista.get(j + 1));

                    lista.set(j + 1, pomoc);
                }
            }
        }

        wyswietl();
    }
}
