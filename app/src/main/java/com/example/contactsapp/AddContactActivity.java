package com.example.contactsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail, etCompany;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_add_contact);

        db = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etCompany = findViewById(R.id.etCompany);

        Button btn = findViewById(R.id.btnSave);

        btn.setOnClickListener(v -> {
            if (db.insertContact(
                    etName.getText().toString(),
                    etPhone.getText().toString(),
                    etEmail.getText().toString(),
                    etCompany.getText().toString())) {
                Toast.makeText(this, "Contacto guardado", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
