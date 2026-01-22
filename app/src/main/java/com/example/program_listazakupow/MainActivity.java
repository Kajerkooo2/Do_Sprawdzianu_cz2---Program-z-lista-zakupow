package com.example.program_listazakupow;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Główna aktywność aplikacji. Zarządza interfejsem i logiką listy zakupów.
 * Używa klasy Produkt dla obiektowości.
 */
public class MainActivity extends AppCompatActivity {

    // Zmienne do widoków
    private EditText editTextNazwa;
    private EditText editTextCena;
    private EditText editTextKategoria;
    private Button buttonDodaj;
    private ListView listViewProdukty;
    private Spinner spinnerKategorie;
    private Button buttonWypisz;

    // Oryginalne dane: wszystkie produkty i ich stany skreślenia
    private List<Produkt> wszystkieProdukty = new ArrayList<>();
    private List<Boolean> wszystkieSkreslone = new ArrayList<>();

    // Wyświetlane dane (filtrowane)
    private List<Produkt> wyswietlaneProdukty = new ArrayList<>();
    private List<Integer> indeksyOryginalne = new ArrayList<>(); // Mapowanie do oryginalnych indeksów

    // Adapter dla ListView
    private ArrayAdapter<Produkt> adapterProdukty;

    // Adapter dla Spinnera
    private ArrayAdapter<String> adapterKategorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicjalizacja widoków
        editTextNazwa = findViewById(R.id.editTextNazwa);
        editTextCena = findViewById(R.id.editTextCena);
        editTextKategoria = findViewById(R.id.editTextKategoria);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listViewProdukty = findViewById(R.id.listViewProdukty);
        spinnerKategorie = findViewById(R.id.spinnerKategorie);
        buttonWypisz = findViewById(R.id.buttonWypisz);

        // Dodaj hardcoded produkty
        dodajHardcodedProdukty();

        // Ustaw adapter dla ListView (custom, aby obsługiwać skreślenie)
        adapterProdukty = new ArrayAdapter<Produkt>(this, android.R.layout.simple_list_item_1, wyswietlaneProdukty) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                TextView textView = (TextView) super.getView(position, convertView, parent);

                // Pobierz oryginalny indeks i stan
                int originalIndex = indeksyOryginalne.get(position);
                if (wszystkieSkreslone.get(originalIndex)) {
                    textView.setBackgroundColor(Color.LTGRAY); // Szare tło
                    textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // Przekreślenie
                } else {
                    textView.setBackgroundColor(Color.TRANSPARENT); // Normalne tło
                    textView.setPaintFlags(textView.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG); // Bez przekreślenia
                }

                return textView;
            }
        };
        listViewProdukty.setAdapter(adapterProdukty);

        // Adapter dla Spinnera
        adapterKategorie = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
        adapterKategorie.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerKategorie.setAdapter(adapterKategorie);

        // Listener na dodawanie produktu
        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dodajProdukt();
            }
        });

        // Listener na kliknięcie w produkt (toggle skreślenia)
        listViewProdukty.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Pobierz oryginalny indeks i toggle stanu
                int originalIndex = indeksyOryginalne.get(position);
                wszystkieSkreslone.set(originalIndex, !wszystkieSkreslone.get(originalIndex));
                adapterProdukty.notifyDataSetChanged(); // Odśwież widok (bez zmiany listy)
            }
        });

        // Listener na wybór kategorii w spinnerze (filtruj listę)
        spinnerKategorie.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String wybranaKategoria = (String) parent.getItemAtPosition(position);
                aktualizujListe(wybranaKategoria);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Nic nie rób
            }
        });

        // Listener na wypisanie kategorii do spinnera
        buttonWypisz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                wypiszKategorie();
            }
        });

        // Na start pokaż wszystkie produkty
        aktualizujListe("Wszystkie");
    }

    /**
     * Dodaje hardcoded produkty na start.
     */
    private void dodajHardcodedProdukty() {
        // Przykładowe dwa produkty
        wszystkieProdukty.add(new Produkt("mleko", 3.0, "nabial"));
        wszystkieSkreslone.add(false);

        wszystkieProdukty.add(new Produkt("chleb", 5.0, "pieczywo"));
        wszystkieSkreslone.add(false);
    }

    /**
     * Dodaje produkt na podstawie danych z EditText.
     */
    private void dodajProdukt() {
        String nazwa = editTextNazwa.getText().toString().trim();
        String cenaStr = editTextCena.getText().toString().trim();
        String kategoria = editTextKategoria.getText().toString().trim();

        if (nazwa.isEmpty() || cenaStr.isEmpty() || kategoria.isEmpty()) {
            Toast.makeText(this, "Wypełnij wszystkie pola", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double cena = Double.parseDouble(cenaStr);

            // Utwórz obiekt Produkt
            Produkt produkt = new Produkt(nazwa, cena, kategoria);

            // Dodaj do oryginalnych list
            wszystkieProdukty.add(produkt);
            wszystkieSkreslone.add(false); // Nowy produkt nie skreślony

            // Odśwież wyświetlanie (z bieżącym filtrem)
            String wybranaKategoria = (String) spinnerKategorie.getSelectedItem();
            aktualizujListe(wybranaKategoria != null ? wybranaKategoria : "Wszystkie");

            // Wyczyść pola
            editTextNazwa.setText("");
            editTextCena.setText("");
            editTextKategoria.setText("");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Cena musi być liczbą", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Wypisuje unikalne kategorie do spinnera, z opcją "Wszystkie" na początku.
     */
    private void wypiszKategorie() {
        Set<String> unikalneKategorie = new HashSet<>();
        for (Produkt p : wszystkieProdukty) {
            unikalneKategorie.add(p.getKategoria());
        }

        // Wyczyść i dodaj "Wszystkie" + unikalne
        adapterKategorie.clear();
        adapterKategorie.add("Wszystkie");
        adapterKategorie.addAll(unikalneKategorie);
        adapterKategorie.notifyDataSetChanged();

        // Domyślnie wybierz "Wszystkie"
        spinnerKategorie.setSelection(0);
    }

    /**
     * Aktualizuje wyświetlaną listę produktów na podstawie wybranej kategorii.
     *
     * @param kategoria Wybrana kategoria ("Wszystkie" dla wszystkich).
     */
    private void aktualizujListe(String kategoria) {
        wyswietlaneProdukty.clear();
        indeksyOryginalne.clear();

        for (int i = 0; i < wszystkieProdukty.size(); i++) {
            Produkt p = wszystkieProdukty.get(i);
            if ("Wszystkie".equals(kategoria) || p.getKategoria().equals(kategoria)) {
                wyswietlaneProdukty.add(p);
                indeksyOryginalne.add(i);
            }
        }

        adapterProdukty.notifyDataSetChanged();
    }
}