package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

// 1. النشاط الرئيسي لعرض دليل خبراء الطوارئ وتصفيتهم والانتقال للتفاصيل
public class MainActivity extends AppCompatActivity {

    // 2. مفاتيح تمرير البيانات مسبوقة بالاحرف الاولى الكبيرة
    public static final String EXTRA_EXPERT_NOM = "JBF_EXPERT_NOM";
    public static final String EXTRA_EXPERT_SPECIALITE = "JBF_EXPERT_SPECIALITE";
    public static final String EXTRA_EXPERT_TARIF = "JBF_EXPERT_TARIF";
    public static final String EXTRA_EXPERT_TELEPHONE = "JBF_EXPERT_TELEPHONE";
    public static final String EXTRA_EXPERT_EMAIL = "JBF_EXPERT_EMAIL";
    public static final String EXTRA_EXPERT_LATITUDE = "JBF_EXPERT_LATITUDE";
    public static final String EXTRA_EXPERT_LONGITUDE = "JBF_EXPERT_LONGITUDE";
    public static final String EXTRA_EXPERT_DISPONIBLE = "JBF_EXPERT_DISPONIBLE";
    public static final String EXTRA_EXPERT_ICONE = "JBF_EXPERT_ICONE";
    public static final String EXTRA_EXPERT_POSITION = "JBF_EXPERT_POSITION";
    public static final String EXTRA_EXPERT_TOTAL = "JBF_EXPERT_TOTAL";

    private final List<Expert> tousLesExperts = new ArrayList<>();
    private final List<Expert> expertsAffiches = new ArrayList<>();
    private ExpertAdapter adapter;
    private CheckBox cbDisponiblesUniquement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. ربط عناصر الواجهة
        cbDisponiblesUniquement = findViewById(R.id.cbDisponiblesUniquement);
        ListView lvExperts = findViewById(R.id.lvExperts);

        // 4. تحميل 12 خبيرا على الاقل في الذاكرة
        chargerExperts();

        // 5. تهيئة القائمة المعروضة وانشاء المحول مرة واحدة فقط
        expertsAffiches.addAll(tousLesExperts);
        adapter = new ExpertAdapter(this, expertsAffiches);
        lvExperts.setAdapter(adapter);

        // 6. تحديث القائمة على نفس المحول دون اعادة انشائه عند تغيير الفلتر
        cbDisponiblesUniquement.setOnCheckedChangeListener((buttonView, isChecked) -> mettreAJourListe(isChecked));

        // 7. فتح شاشة التفاصيل عند الضغط على اي عنصر في القائمة
        lvExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expertSelectionne = expertsAffiches.get(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_EXPERT_NOM, expertSelectionne.getNom());
            intent.putExtra(EXTRA_EXPERT_SPECIALITE, expertSelectionne.getSpecialite());
            intent.putExtra(EXTRA_EXPERT_TARIF, expertSelectionne.getTarifHoraire());
            intent.putExtra(EXTRA_EXPERT_TELEPHONE, expertSelectionne.getTelephone());
            intent.putExtra(EXTRA_EXPERT_EMAIL, expertSelectionne.getEmail());
            intent.putExtra(EXTRA_EXPERT_LATITUDE, expertSelectionne.getLatitude());
            intent.putExtra(EXTRA_EXPERT_LONGITUDE, expertSelectionne.getLongitude());
            intent.putExtra(EXTRA_EXPERT_DISPONIBLE, expertSelectionne.isEstDisponible());
            intent.putExtra(EXTRA_EXPERT_ICONE, expertSelectionne.getIconeResId());
            intent.putExtra(EXTRA_EXPERT_POSITION, position + 1);
            intent.putExtra(EXTRA_EXPERT_TOTAL, expertsAffiches.size());
            startActivity(intent);
        });
    }

    // 8. تصفية القائمة في نفس الكائن المرتبط بالمحول دون انشاء محول جديد
    private void mettreAJourListe(boolean uniquementDisponibles) {
        expertsAffiches.clear();
        for (Expert expert : tousLesExperts) {
            if (!uniquementDisponibles || expert.isEstDisponible()) {
                expertsAffiches.add(expert);
            }
        }
        adapter.notifyDataSetChanged();
    }

    // 9. تعبئة قائمة تضم 12 خبيرا متنوعا في التخصصات والاسعار والتوفر
    private void chargerExperts() {
        int iconeOutil = android.R.drawable.ic_menu_manage;
        int iconeInfo = android.R.drawable.ic_menu_info_details;
        int iconeCall = android.R.drawable.ic_menu_call;
        int iconeMap = android.R.drawable.ic_menu_mylocation;

        tousLesExperts.add(new Expert("Karim Ben Ali", "Plombier", 40.0, "+21620111222", "karim.plombier@sos.tn", 36.8065, 10.1815, true, iconeOutil));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier", 65.0, "+21621222333", "sami.serrurier@sos.tn", 36.8188, 10.1659, false, iconeOutil));
        tousLesExperts.add(new Expert("Nadia Gharbi", "Réparateur de machine à café", 35.0, "+21622333444", "nadia.cafe@sos.tn", 36.8340, 10.2400, true, iconeInfo));
        tousLesExperts.add(new Expert("Youssef Mansouri", "Réparateur Telecom", 55.0, "+21623444555", "youssef.telecom@sos.tn", 36.8510, 10.1950, false, iconeCall));
        tousLesExperts.add(new Expert("Amira Chaouch", "Électricien", 45.0, "+21624555666", "amira.elec@sos.tn", 36.7990, 10.1710, true, iconeOutil));
        tousLesExperts.add(new Expert("Mehdi Jaziri", "Plombier", 70.0, "+21625666777", "mehdi.plombier@sos.tn", 36.8620, 10.2750, false, iconeMap));
        tousLesExperts.add(new Expert("Leila Bouazizi", "Serrurier", 38.0, "+21626777888", "leila.serrurier@sos.tn", 36.7820, 10.2140, true, iconeOutil));
        tousLesExperts.add(new Expert("Walid Khelifi", "Réparateur de machine à café", 50.0, "+21627888999", "walid.cafe@sos.tn", 36.8900, 10.1800, false, iconeInfo));
        tousLesExperts.add(new Expert("Salma Mejri", "Réparateur Telecom", 42.0, "+21628999000", "salma.telecom@sos.tn", 36.7510, 10.2280, true, iconeCall));
        tousLesExperts.add(new Expert("Rami Dridi", "Chauffagiste / Clim", 80.0, "+21629101010", "rami.clim@sos.tn", 36.8420, 10.1530, false, iconeMap));
        tousLesExperts.add(new Expert("Ines Ayadi", "Électricien", 48.0, "+21650202020", "ines.elec@sos.tn", 36.8120, 10.2950, true, iconeOutil));
        tousLesExperts.add(new Expert("Bilel Sassi", "Plombier", 52.0, "+21651303030", "bilel.plombier@sos.tn", 36.7700, 10.1450, true, iconeOutil));
    }
}