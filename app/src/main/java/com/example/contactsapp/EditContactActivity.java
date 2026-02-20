package com.example.contactsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditContactActivity extends AppCompatActivity {

    int id;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_contact);

        db = new DatabaseHelper(this);

        EditText n = findViewById(R.id.etName);
        EditText p = findViewById(R.id.etPhone);
        EditText e = findViewById(R.id.etEmail);
        EditText c = findViewById(R.id.etCompany);
        Button btn = findViewById(R.id.btnSave);

        id = getIntent().getIntExtra("id", -1);
        n.setText(getIntent().getStringExtra("name"));
        p.setText(getIntent().getStringExtra("phone"));
        e.setText(getIntent().getStringExtra("email"));
        c.setText(getIntent().getStringExtra("company"));

        btn.setOnClickListener(v -> {
            if (db.updateContact(id,
                    n.getText().toString(),
                    p.getText().toString(),
                    e.getText().toString(),
                    c.getText().toString())) {
                Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
