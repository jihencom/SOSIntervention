package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// 1. شاشة تفاصيل الخبير وتنفيذ الاجراءات السريعة للاتصال والخريطة وطلب عرض السعر
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 2. جلب البيانات المرسلة من النشاط الرئيسي عبر Intent
        Intent intentRecu = getIntent();
        String nom = intentRecu.getStringExtra(MainActivity.EXTRA_EXPERT_NOM);
        String specialite = intentRecu.getStringExtra(MainActivity.EXTRA_EXPERT_SPECIALITE);
        double tarif = intentRecu.getDoubleExtra(MainActivity.EXTRA_EXPERT_TARIF, 0.0);
        String telephone = intentRecu.getStringExtra(MainActivity.EXTRA_EXPERT_TELEPHONE);
        String email = intentRecu.getStringExtra(MainActivity.EXTRA_EXPERT_EMAIL);
        double latitude = intentRecu.getDoubleExtra(MainActivity.EXTRA_EXPERT_LATITUDE, 36.8065);
        double longitude = intentRecu.getDoubleExtra(MainActivity.EXTRA_EXPERT_LONGITUDE, 10.1815);
        boolean disponible = intentRecu.getBooleanExtra(MainActivity.EXTRA_EXPERT_DISPONIBLE, false);
        int iconeResId = intentRecu.getIntExtra(MainActivity.EXTRA_EXPERT_ICONE, android.R.drawable.ic_menu_manage);
        int position = intentRecu.getIntExtra(MainActivity.EXTRA_EXPERT_POSITION, 1);
        int total = intentRecu.getIntExtra(MainActivity.EXTRA_EXPERT_TOTAL, 1);

        // 3. ربط عناصر الواجهة
        TextView tvRangExpert = findViewById(R.id.tvRangExpert);
        ImageView imgDetailIcone = findViewById(R.id.imgDetailIcone);
        TextView tvDetailNom = findViewById(R.id.tvDetailNom);
        TextView tvDetailSpecialite = findViewById(R.id.tvDetailSpecialite);
        TextView tvDetailTarif = findViewById(R.id.tvDetailTarif);
        TextView tvDetailDisponibilite = findViewById(R.id.tvDetailDisponibilite);
        TextView tvDetailTelephone = findViewById(R.id.tvDetailTelephone);
        TextView tvDetailEmail = findViewById(R.id.tvDetailEmail);
        TextView tvDetailCoordonnees = findViewById(R.id.tvDetailCoordonnees);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnVoirCarte = findViewById(R.id.btnVoirCarte);
        Button btnDemanderDevis = findViewById(R.id.btnDemanderDevis);

        // 4. عرض تفاصيل الخبير على الشاشة
        tvRangExpert.setText("Expert " + position + " / " + total);
        imgDetailIcone.setImageResource(iconeResId);
        tvDetailNom.setText(nom);
        tvDetailSpecialite.setText("Spécialité : " + specialite);
        tvDetailTarif.setText("Tarif horaire : " + (int) tarif + " DT/h");
        tvDetailDisponibilite.setText(disponible ? "Statut : Disponible" : "Statut : Indisponible");
        tvDetailTelephone.setText("Téléphone : " + telephone);
        tvDetailEmail.setText("Email : " + email);
        tvDetailCoordonnees.setText("Coordonnées : " + latitude + ", " + longitude);

        // 5. زر الاتصال عبر فتح شاشة الاتصال دون اتصال مباشر تلقائي
        btnAppeler.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            if (callIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(callIntent);
            } else {
                Toast.makeText(this, "Aucune application d'appel disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 6. زر عرض موقع الخبير على الخريطة عبر احداثياته واسمه
        btnVoirCarte.setOnClickListener(v -> {
            String uriGeo = "geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")";
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(uriGeo));
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, "Aucune application de carte disponible", Toast.LENGTH_SHORT).show();
            }
        });

        // 7. زر طلب عرض سعر عبر البريد الالكتروني بموضوع ونص جاهزين وتوقيع المعدة
        btnDemanderDevis.setOnClickListener(v -> {
            String sujet = "Demande de devis - " + specialite;
            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en " + specialite + ".\n\n"
                    + "Cordialement,\nJihen Bdira Filali";

            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:" + Uri.encode(email)
                    + "?subject=" + Uri.encode(sujet)
                    + "&body=" + Uri.encode(corps)));

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(this, "Aucune application de messagerie disponible", Toast.LENGTH_SHORT).show();
            }
        });
    }
}