LinearLayout:
android:orientation="vertical|horizontal": Określa kierunek układania dzieci (pionowo lub poziomo). Używany do kontenera przycisku i EditTextów.
android:layout_width="match_parent|wrap_content": Szerokość – dopasuj do rodzica lub owijaj zawartość..
android:layout_height="match_parent|wrap_content": Analogicznie dla wysokości.
android:gravity="center_vertical|center_horizontal|center": Wyrównanie dzieci wewnątrz layoutu (np. centrowanie przycisku).
android:layout_weight="1": Rozdziela przestrzeń proporcjonalnie (użyty dla EditTextów po prawej).

Button:
android:text="LOSUJ": Tekst na przycisku.
android:layout_marginEnd="32dp": Margines od końca (prawej strony w LTR).
android:background="@color/colorAccent": Tło (kolor lub drawable).
android:onClick="metodaWJava": Bezpośrednie przypisanie metody kliknięcia (alternatywa dla setOnClickListener w Java).

EditText:
android:hint="od": Podpowiedź tekstu.
android:inputType="number": Typ wejścia (np. number dla liczb, textPassword dla haseł).
android:maxLength="10": Maksymalna długość tekstu.
android:imeOptions="actionDone": Opcje klawiatury (np. przycisk "Done").

ListView (jak w zmodyfikowanej apce):
android:divider="#000000": Kolor linii dzielącej między itemami.
android:dividerHeight="1dp": Wysokość dividera.
android:listSelector="@drawable/selektor": Tło dla zaznaczonych itemów.
android:footerDividersEnabled="false": Wyłącza dividery na końcu listy.

TextView (np. w custom_list_item.xml):
android:gravity="center": Centrowanie tekstu (jak w twoim custom itemie).
android:textSize="24sp": Rozmiar tekstu (użyj sp dla skalowalności).
android:textColor="#000000": Kolor tekstu.
android:padding="8dp": Wewnętrzny odstęp.
android:ellipsize="end": Skracanie długiego tekstu z "...".

Ogólne atrybuty XML:
android:id="@+id/nazwa": Unikalny ID do findViewById w Java.
android:layout_marginTop="16dp": Marginesy (top, bottom, start, end).
tools:context=".MainActivity": Dla podglądu w edytorze.
xmlns:android="http://schemas.android.com/apk/res/android": Podstawowy namespace.


Przydatne schematy i funkcje w Java dla Android (w kontekście apki z ListView, losowaniem i UI)

Schemat adapterów dla ListView/RecyclerView:
ArrayAdapter: Prosty adapter dla listy obiektów (np. Integer). Schemat: new ArrayAdapter<>(context, layoutResource, listaDanych); – jak w twoim kodzie. Użyj dla prostych list tekstowych.
Custom Adapter: Rozszerz BaseAdapter lub ArrayAdapter dla bardziej złożonych itemów. Schemat:Javapublic class CustomAdapter extends ArrayAdapter<Integer> {
    public CustomAdapter(Context context, List<Integer> data) {
        super(context, R.layout.custom_list_item, data);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.custom_list_item, parent, false);
        }
        TextView tv = convertView.findViewById(R.id.textView); // Jeśli dodasz ID w XML
        tv.setText(String.valueOf(getItem(position)));
        return convertView;
    }
}
Użyj notifyDataSetChanged() po zmianie danych, by odświeżyć widok.

RecyclerView.Adapter: Bardziej wydajny dla dużych list (zamiast ListView). Schemat: Rozszerz RecyclerView.Adapter<ViewHolder>, z metodami onCreateViewHolder, onBindViewHolder, getItemCount.

Obsługa kliknięć i wydarzeń:
setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { ... } });: Jak w twoim przycisku.
Dla ListView: listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { @Override public void onItemClick(AdapterView<?> parent, View view, int position, long id) { Integer liczba = (Integer) parent.getItemAtPosition(position); } }); – Kliknięcie na item.
TextWatcher dla EditText: Monitoruj zmiany tekstu. Schemat: editText.addTextChangedListener(new TextWatcher() { ... });.

Losowanie i kolekcje:
Random random = new Random(); int liczba = random.nextInt(max - min + 1) + min;: Jak w twoim kodzie.
HashSet<Integer>: Dla unikalności (add, contains, size).
ArrayList<Integer>: Dla listy z kolejnością (add, get, size). Użyj z adapterem.
Collections.shuffle(lista);: Losowe przemieszanie listy (alternatywa dla manualnego losowania).

Obsługa błędów i walidacja:
try { int val = Integer.parseInt(text); } catch (NumberFormatException e) { Toast.makeText(context, "Błąd", Toast.LENGTH_SHORT).show(); }: Jak w twojej metodzie.
if (editText.getText().toString().isEmpty()) { ... }: Sprawdź pusty input.

Zaawansowane funkcje UI:
LayoutInflater.from(context).inflate(R.layout.custom, parent, false);: Inflacja custom layoutu w adapterze.
Toast.makeText(context, "Wiadomość", Toast.LENGTH_SHORT).show();: Szybkie powiadomienia.
findViewById(R.id.id);: Pobieranie widoków.
