package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

// el Adapter howa el wasit bin el liste mta3 les experts w el ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        // 0 5ater na7na bidna bch nasn3ou el layout fi getView()
        super(context, 0, experts);
    }

    // getView() tet3ayyet 3la kol star bch yodhhor fel ecran
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // ken ma 3andnach vue 9dima nest3mlouha mara o5ra, nasn3ou wa7da jdida
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // njibou el expert eli fel position hadhi
        Expert expert = getItem(position);

        // nlawjou 3al les elements mta3 el star
        ImageView imgIcone = convertView.findViewById(R.id.img_icone);
        TextView txtNom = convertView.findViewById(R.id.txt_nom);
        TextView txtSpecialite = convertView.findViewById(R.id.txt_specialite);
        TextView txtTarif = convertView.findViewById(R.id.txt_tarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // n3abbiwhom bel m3loumet
        imgIcone.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText((int) expert.getTarifHoraire() + " DT/h");

        // loun el pastille 3la 7sab disponibilite
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // regle: mouch disponible W soum akther men 50 DT
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            // fond gris fete7
            convertView.setBackgroundColor(Color.LTGRAY);
            // el soum a7mer w mchattab
            txtTarif.setTextColor(Color.RED);
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // lazem nraj3ou el style el 3adi 5ater el vue tet3awed tetesta3mel
            convertView.setBackgroundColor(Color.WHITE);
            txtTarif.setTextColor(Color.BLACK);
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}