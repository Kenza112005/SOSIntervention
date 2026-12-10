package com.example.sosintervention;

import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // nesta9blou el Intent eli jey men MainActivity
        Intent recu = getIntent();
        String nom = recu.getStringExtra("KZ_EXPERT_NOM");
        String specialite = recu.getStringExtra("KZ_EXPERT_SPECIALITE");
        double tarif = recu.getDoubleExtra("KZ_EXPERT_TARIF", 0);
        String telephone = recu.getStringExtra("KZ_EXPERT_TELEPHONE");
        String email = recu.getStringExtra("KZ_EXPERT_EMAIL");
        double latitude = recu.getDoubleExtra("KZ_EXPERT_LATITUDE", 0);
        double longitude = recu.getDoubleExtra("KZ_EXPERT_LONGITUDE", 0);
        boolean disponible = recu.getBooleanExtra("KZ_EXPERT_DISPONIBLE", false);
        int icone = recu.getIntExtra("KZ_EXPERT_ICONE", 0);
        int position = recu.getIntExtra("KZ_EXPERT_POSITION", 0);
        int total = recu.getIntExtra("KZ_EXPERT_TOTAL", 0);

        // nwarriw el profil el kamel
        ((ImageView) findViewById(R.id.detail_icone)).setImageResource(icone);
        ((TextView) findViewById(R.id.detail_nom)).setText(nom);
        ((TextView) findViewById(R.id.detail_specialite)).setText(specialite);
        ((TextView) findViewById(R.id.detail_rang))
                .setText("Intervenant n°" + position + " sur " + total);
        ((TextView) findViewById(R.id.detail_tarif)).setText((int) tarif + " DT/h");
        ((TextView) findViewById(R.id.detail_disponibilite))
                .setText(disponible ? "Disponible" : "Indisponible");
        ((TextView) findViewById(R.id.detail_telephone)).setText(telephone);
        ((TextView) findViewById(R.id.detail_email)).setText(email);
        ((TextView) findViewById(R.id.detail_position_gps))
                .setText(latitude + ", " + longitude);
        // bouton Appeler: n7ellou el composeur w el numero ma7tout
        Button btnAppeler = findViewById(R.id.btn_appeler);
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
                lancer(intent, "Aucune application pour appeler");
            }
        });
        // bouton Localiser: n7ellou el carte 3al les coordonnees GPS
        Button btnLocaliser = findViewById(R.id.btn_localiser);
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String coord = latitude + "," + longitude;
                Uri uri = Uri.parse("geo:" + coord + "?q=" + coord);
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                lancer(intent, "Aucune application de cartographie disponible");
            }
        });
        // bouton Devis: email 7adher (destinataire, objet, message)
        Button btnDevis = findViewById(R.id.btn_devis);
        btnDevis.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
                intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
                // el message lazem youfa b el esm w la9ab (signature)
                String message = "Bonjour " + nom + ",\n\n"
                        + "Je souhaite un devis pour une intervention (" + specialite + ").\n\n"
                        + "Cordialement,\n"
                        + "Kenza Zouabi";
                intent.putExtra(Intent.EXTRA_TEXT, message);
                lancer(intent, "Aucune application de messagerie disponible");
            }
        });
    }
    // 9bal startActivity() nthabtou li fama application tnajem ta3mel el 7aja
    private void lancer(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}