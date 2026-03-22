package com.example.lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SECONDActivity extends AppCompatActivity {

    private TextView AFFICHAGE;
    private Button RETURN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        AFFICHAGE     = findViewById(R.id.Affichageee);
        RETURN = findViewById(R.id.returnn);

        String sNamee    = getIntent().getStringExtra("Your full name");
        String sEmaill   = getIntent().getStringExtra("Your email");
        String sPhonee   = getIntent().getStringExtra("Your phone number");
        String sAdressee = getIntent().getStringExtra("Your address");
        String sCityy    = getIntent().getStringExtra("Your city");

        AFFICHAGE.setText(
                "FULL NAME : " + sNamee + "\n" +
                        "EMAIL : " + sEmaill + "\n" +
                        "NUMBER : " + sPhonee + "\n" +
                        "ADRESS : " + sAdressee + "\n" +
                        "CITY : " + sCityy
        );

        RETURN.setOnClickListener(v -> finish());
    }
}