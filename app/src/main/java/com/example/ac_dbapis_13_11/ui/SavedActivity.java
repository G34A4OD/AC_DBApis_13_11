package com.example.ac_dbapis_13_11.ui;


import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_dbapis_13_11.R;
import com.example.ac_dbapis_13_11.db.DBHelper;
import com.example.ac_dbapis_13_11.model.Character;
import com.example.ac_dbapis_13_11.ui.adapter.CharacterAdapter;

import java.util.List;

public class SavedActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private EditText etSearchSaved;
    private DBHelper db;
    private CharacterAdapter adapter;
    private List<Character> savedList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved);

        recycler = findViewById(R.id.recyclerSaved);
        etSearchSaved = findViewById(R.id.etSearchSaved);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        db = new DBHelper(this);
        loadSaved();

        etSearchSaved.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                search(s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadSaved() {
        savedList = db.getAllFavorites();
        if (adapter == null) {
            adapter = new CharacterAdapter(this, savedList, new CharacterAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(Character c) {
                    Toast.makeText(SavedActivity.this, "ID: " + c.getId(), Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onSaveClick(Character c) {
                    db.deleteFavorite(c.getId());
                    Toast.makeText(SavedActivity.this, "Eliminado: " + c.getName(), Toast.LENGTH_SHORT).show();
                    loadSaved();
                }
            }, true);
            recycler.setAdapter(adapter);
        } else {
            adapter.updateList(savedList);
        }
    }

    private void search(String query) {
        List<Character> result;
        if (query.isEmpty()) {
            result = db.getAllFavorites();
        } else {
            result = db.searchFavorites(query);
        }
        
        if (adapter == null) {
            adapter = new CharacterAdapter(this, result, new CharacterAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(Character c) {
                    Toast.makeText(SavedActivity.this, "ID: " + c.getId(), Toast.LENGTH_SHORT).show();
                }
                @Override
                public void onSaveClick(Character c) {
                    db.deleteFavorite(c.getId());
                    Toast.makeText(SavedActivity.this, "Eliminado: " + c.getName(), Toast.LENGTH_SHORT).show();
                    String currentQuery = etSearchSaved.getText().toString();
                    search(currentQuery);
                }
            }, true);
            recycler.setAdapter(adapter);
        } else {
            adapter.updateList(result);
        }
    }
}

