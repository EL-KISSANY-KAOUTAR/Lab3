package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare the 5 input fields of the form
    private EditText NAME, EMAIL, NUMBER, ADRESS, CITY;

    // Declare the Send button
    private Button BTNSEND;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        // Link this Activity to its XML layout
        setContentView(R.layout.activity_main);

        // Link each Java variable to its corresponding XML
        NAME     = findViewById(R.id.name);
        EMAIL   = findViewById(R.id.email);
        NUMBER   = findViewById(R.id.number);
        ADRESS = findViewById(R.id.adress);
        CITY   = findViewById(R.id.city);
        BTNSEND = findViewById(R.id.btnsendd);

        // Listen for a click on the Send button
        BTNSEND.setOnClickListener(v -> {
            // 6.1) Lire le texte des champs
            String sNAMEE     = NAME.getText().toString().trim();
            String sEMAILL   = EMAIL.getText().toString().trim();
            String sNUMBERR   = NUMBER.getText().toString().trim();
            String sADRESSS = ADRESS.getText().toString().trim();
            String sCITYY   = CITY.getText().toString().trim();

            // Validation — Name and Email are required
            if (sNAMEE.isEmpty() || sEMAILL.isEmpty()) {
                Toast.makeText(this, "Nom et Email sont obligatoires.", Toast.LENGTH_SHORT).show();
                return; // stoppe l'envoi
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(sEMAILL).matches()) {
                Toast.makeText(this, "Email invalide.", Toast.LENGTH_SHORT).show();
                return;
            }
            // Build an explicit Intent
            Intent i = new Intent(MainActivity.this, SECONDActivity.class);


            i.putExtra("Your full name", sNAMEE);
            i.putExtra("Your email", sEMAILL);
            i.putExtra("Your phone number", sNUMBERR);
            i.putExtra("Your address", sADRESSS);
            i.putExtra("Your city", sCITYY);

            //  Launch Screen2Activity with the data
            startActivity(i);
        });
    }
}