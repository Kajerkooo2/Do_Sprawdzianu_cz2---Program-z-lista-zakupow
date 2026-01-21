package com.example.program_listazakupow;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

/**
 * Główna klasa aplikacji. Prosta lista zakupów z ListView.
 * Dodaje produkty, skreśla po kliknięciu (szare tło i przekreślenie).
 */
public class MainActivity extends AppCompatActivity {

    // Zmienne do widoków
    private EditText editTextProdukt;
    private Button buttonDodaj;
    private ListView listViewProdukty;

    // Dane: lista produktów i ich stany (czy skreślone)
    // Inicjalizujemy z hardcoded produktami (na twardo)
    private ArrayList<String> produkty = new ArrayList<String>() {{
        add("mleko");
        add("chleb");
        add("sok");
    }};
    private ArrayList<Boolean> skreslone = new ArrayList<Boolean>() {{
        add(false);
        add(false);
        add(false);
    }};

    // Adapter dla ListView
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicjalizacja widoków
        editTextProdukt = findViewById(R.id.editTextProdukt);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listViewProdukty = findViewById(R.id.listViewProdukty);

        // Ustaw adapter (custom, bo potrzebujemy modyfikować widoki)
        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, produkty) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                TextView textView = (TextView) super.getView(position, convertView, parent);

                // Ustaw styl w zależności od stanu
                if (skreslone.get(position)) {
                    textView.setBackgroundColor(Color.LTGRAY); // Szare tło
                    textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // Przekreślenie
                } else {
                    textView.setBackgroundColor(Color.TRANSPARENT); // Normalne tło
                    textView.setPaintFlags(textView.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG); // Bez przekreślenia
                }

                return textView;
            }
        };
        listViewProdukty.setAdapter(adapter);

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
                // Toggle stanu
                skreslone.set(position, !skreslone.get(position));
                adapter.notifyDataSetChanged(); // Odśwież listę
            }
        });
    }

    /**
     * Dodaje produkt z EditText do listy.
     */
    private void dodajProdukt() {
        String produkt = editTextProdukt.getText().toString().trim();
        if (produkt.isEmpty()) {
            Toast.makeText(this, "Wpisz nazwę produktu", Toast.LENGTH_SHORT).show();
            return;
        }

        // Dodaj do list
        produkty.add(produkt);
        skreslone.add(false); // Nowy produkt nie skreślony

        // Odśwież adapter
        adapter.notifyDataSetChanged();

        // Wyczyść pole
        editTextProdukt.setText("");
    }


}