package com.view.notesapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private DatabaseHelper dbHelper;
    private NoteAdapter adapter;
    private ArrayList<String> notes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);
        dbHelper = new DatabaseHelper(this);

        notes = dbHelper.getAllNotes();
        adapter = new NoteAdapter(this, notes, dbHelper);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> showAddNoteDialog());
    }

    private void showAddNoteDialog() {
        EditText input = new EditText(this);
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("New Note");
        dialog.setView(input);
        dialog.setPositiveButton("Add", (dialog1, which) -> {
            String note = input.getText().toString().trim();
            if (!note.isEmpty()) {
                dbHelper.addNote(note);
                notes.clear();
                notes.addAll(dbHelper.getAllNotes());
                adapter.notifyDataSetChanged();
            }
        });
        dialog.setNegativeButton("Cancel", null);
        dialog.show();
    }
}
