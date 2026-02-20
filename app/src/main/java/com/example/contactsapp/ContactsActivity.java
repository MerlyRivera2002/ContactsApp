package com.example.contactsapp;

import android.database.Cursor;
import android.os.Bundle;
import android.content.Intent;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class ContactsActivity extends AppCompatActivity {

    RecyclerView recycler;
    Button btnAdd;
    DatabaseHelper db;
    List<Contact> list;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_contacts);

        recycler = findViewById(R.id.recyclerContacts);
        btnAdd = findViewById(R.id.btnAdd);
        db = new DatabaseHelper(this);

        recycler.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddContactActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        load();
    }

    void load() {
        list = new ArrayList<>();
        Cursor c = db.getAllContacts();
        while (c.moveToNext()) {
            list.add(new Contact(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3),
                    c.getString(4)
            ));
        }
        c.close();

        recycler.setAdapter(new ContactAdapter(list, contact -> {
            new AlertDialog.Builder(this)
                    .setTitle("Eliminar contacto")
                    .setMessage("¿Eliminar este contacto?")
                    .setPositiveButton("Sí", (d, w) -> {
                        db.deleteContact(contact.getId());
                        load();
                    })
                    .setNegativeButton("No", null)
                    .show();
        }));
    }
}
