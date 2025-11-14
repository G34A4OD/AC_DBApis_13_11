package com.example.ac_dbapis_13_11.ui;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_dbapis_13_11.R;
import com.example.ac_dbapis_13_11.api.ApiClient;
import com.example.ac_dbapis_13_11.api.ApiService;
import com.example.ac_dbapis_13_11.db.DBHelper;
import com.example.ac_dbapis_13_11.model.Character;
import com.example.ac_dbapis_13_11.ui.adapter.CharacterAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private EditText etSearch;
    private Button btnSearch;
    private List<Character> characterList = new ArrayList<>();
    private CharacterAdapter adapter;
    private ApiService api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        findViewById(R.id.btnSaved).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SavedActivity.class));
        });

        recycler = findViewById(R.id.recyclerCharacters);
        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);

        recycler.setLayoutManager(new LinearLayoutManager(this));

        api = ApiClient.getClient().create(ApiService.class);

        // Inicializar adapter vacío
        adapter = new CharacterAdapter(this, characterList,
                new CharacterAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(Character c) {
                        Toast.makeText(MainActivity.this, c.getName(), Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onSaveClick(Character c) {
                        DBHelper db = new DBHelper(MainActivity.this);
                        db.addFavorite(c);
                        Toast.makeText(MainActivity.this, "Guardado: " + c.getName(), Toast.LENGTH_SHORT).show();
                    }
                });
        recycler.setAdapter(adapter);

        loadCharacters();

        // Botón de búsqueda
        btnSearch.setOnClickListener(v -> performSearch());

        // Búsqueda al presionar Enter
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH || 
                (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)) {
                performSearch();
                return true;
            }
            return false;
        });

        // Búsqueda en tiempo real (opcional, comentado por ahora)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Si el campo está vacío, cargar todos los personajes
                if (s.toString().trim().isEmpty()) {
                    loadCharacters();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void performSearch() {
        String text = etSearch.getText().toString().trim();
        if (text.isEmpty()) {
            loadCharacters();
            return;
        }

        if (TextUtils.isDigitsOnly(text)) {
            searchById(Integer.parseInt(text));
        } else {
            searchByName(text);
        }
    }

    private void loadCharacters() {
        api.getCharacters().enqueue(new Callback<List<Character>>() {
            @Override
            public void onResponse(Call<List<Character>> call, Response<List<Character>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    characterList = response.body();
                    adapter.updateList(characterList);
                } else {
                    Toast.makeText(MainActivity.this, "Error al obtener datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Character>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchById(int id) {
        api.getCharacterById(id).enqueue(new Callback<Character>() {
            @Override
            public void onResponse(Call<Character> call, Response<Character> response) {
                if (response.isSuccessful() && response.body() != null) {
                    characterList = new ArrayList<>();
                    characterList.add(response.body());
                    adapter.updateList(characterList);
                } else {
                    Toast.makeText(MainActivity.this, "No encontrado", Toast.LENGTH_SHORT).show();
                    characterList = new ArrayList<>();
                    adapter.updateList(characterList);
                }
            }

            @Override
            public void onFailure(Call<Character> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void searchByName(String name) {
        api.searchCharacterByName(name).enqueue(new Callback<List<Character>>() {
            @Override
            public void onResponse(Call<List<Character>> call, Response<List<Character>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    characterList = response.body();
                    adapter.updateList(characterList);
                    if (characterList.isEmpty()) {
                        Toast.makeText(MainActivity.this, "No se encontraron resultados", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "No se encontraron resultados", Toast.LENGTH_SHORT).show();
                    characterList = new ArrayList<>();
                    adapter.updateList(characterList);
                }
            }

            @Override
            public void onFailure(Call<List<Character>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
