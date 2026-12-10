package com.example.sosintervention;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // el liste el kamla (ma nbadlouhach)
    private ArrayList<Expert> tousLesExperts = new ArrayList<>();
    // el liste eli todhhor 3al ecran
    private ArrayList<Expert> expertsAffiches = new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // n3abbiw les experts fel memoire
        chargerExperts();
        // fel loul nwarriwhom el kol
        expertsAffiches.addAll(tousLesExperts);

        // nasn3ou el adapter marra wa7da w narbtouh bel ListView
        ListView listView = findViewById(R.id.liste_experts);
        adapter = new ExpertAdapter(this, expertsAffiches);
        listView.setAdapter(adapter);
        // ki el user yenzel 3al Switch, nfiltriw el liste
        Switch switchDispo = findViewById(R.id.switch_dispo);
        switchDispo.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        filtrer(isChecked);
                    }
                });
        // ki nenzlou 3la star, n7ellou DetailActivity (Intent explicite)
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Expert expert = adapter.getItem(position);
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);

                // nab3thou el m3loumet el kol, les cles tebda b KZ_
                intent.putExtra("KZ_EXPERT_NOM", expert.getNom());
                intent.putExtra("KZ_EXPERT_SPECIALITE", expert.getSpecialite());
                intent.putExtra("KZ_EXPERT_TARIF", expert.getTarifHoraire());
                intent.putExtra("KZ_EXPERT_TELEPHONE", expert.getTelephone());
                intent.putExtra("KZ_EXPERT_EMAIL", expert.getEmail());
                intent.putExtra("KZ_EXPERT_LATITUDE", expert.getLatitude());
                intent.putExtra("KZ_EXPERT_LONGITUDE", expert.getLongitude());
                intent.putExtra("KZ_EXPERT_DISPONIBLE", expert.isEstDisponible());
                intent.putExtra("KZ_EXPERT_ICONE", expert.getIconeResId());
                intent.putExtra("KZ_EXPERT_POSITION", position + 1); // 5ater position tebda men 0
                intent.putExtra("KZ_EXPERT_TOTAL", adapter.getCount());

                startActivity(intent);
            }
        });
    }
    // nbadlou el contenu mta3 nafs el adapter, ma nasn3ouch wa7ed jdid
    private void filtrer(boolean seulementDisponibles) {
        adapter.clear(); // nfarghou el liste eli todhhor
        for (Expert expert : tousLesExperts) {
            if (!seulementDisponibles || expert.isEstDisponible()) {
                adapter.add(expert);
            }
        }
        adapter.notifyDataSetChanged(); // n9oulou lel ListView t3awed tersem
    }

    // 12 experts, fihom disponibles w mouch disponibles
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "20000001",
                "ahmed.bensalah@example.com", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier", 55, "20000002",
                "sami.trabelsi@example.com", 36.8625, 10.1956, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Mouna Gharbi", "Electricienne", 45, "20000003",
                "mouna.gharbi@example.com", 36.8782, 10.3247, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Hichem Jlassi", "Reparateur Telecom", 60, "20000004",
                "hichem.jlassi@example.com", 36.8489, 10.2711, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Nadia Mejri", "Reparatrice machine a cafe", 35, "20000005",
                "nadia.mejri@example.com", 36.8189, 10.1658, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Walid Hammami", "Technicien climatisation", 70, "20000006",
                "walid.hammami@example.com", 36.8665, 10.1647, false, R.drawable.ic_clim));
        tousLesExperts.add(new Expert("Rim Chaabane", "Serruriere", 50, "20000007",
                "rim.chaabane@example.com", 36.836, 10.24, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Karim Ayari", "Plombier", 65, "20000008",
                "karim.ayari@example.com", 36.7435, 10.2317, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Fares Dridi", "Electricien", 55, "20000009",
                "fares.dridi@example.com", 36.8008, 10.1, false, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Ines Khelifi", "Reparatrice Telecom", 30, "20000010",
                "ines.khelifi@example.com", 36.9025, 10.1861, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Anis Mabrouk", "Reparateur machine a cafe", 48, "20000011",
                "anis.mabrouk@example.com", 36.7538, 10.2189, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Salma Nasri", "Technicienne climatisation", 45, "20000012",
                "salma.nasri@example.com", 36.8545, 10.33, true, R.drawable.ic_clim));
    }
}