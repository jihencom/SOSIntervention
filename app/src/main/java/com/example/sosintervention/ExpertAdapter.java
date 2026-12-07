package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

// 1. محول مخصص يرث من ArrayAdapter لعرض قائمة الخبراء داخل ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final Context context;
    private final List<Expert> experts;

    // 2. منشئ المحول لتمرير السياق وقائمة الخبراء المعروضة
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        this.context = context;
        this.experts = experts;
    }

    // 3. بناء وتحديث عرض كل سطر في القائمة حسب حالة الخبير وسعره
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View rowView = convertView;
        if (rowView == null) {
            rowView = LayoutInflater.from(context).inflate(R.layout.item_expert, parent, false);
        }

        // 4. جلب عناصر الواجهة داخل السطر
        LinearLayout itemRootLayout = rowView.findViewById(R.id.itemRootLayout);
        ImageView imgIconeExpert = rowView.findViewById(R.id.imgIconeExpert);
        TextView tvNomExpert = rowView.findViewById(R.id.tvNomExpert);
        TextView tvSpecialiteExpert = rowView.findViewById(R.id.tvSpecialiteExpert);
        TextView tvTarifExpert = rowView.findViewById(R.id.tvTarifExpert);
        ImageView imgDisponibilite = rowView.findViewById(R.id.imgDisponibilite);

        // 5. جلب بيانات الخبير الحالي
        Expert expert = experts.get(position);

        // 6. تعبئة الايقونة والاسم والتخصص والتعريفة
        imgIconeExpert.setImageResource(expert.getIconeResId());
        tvNomExpert.setText(expert.getNom());
        tvSpecialiteExpert.setText(expert.getSpecialite());
        tvTarifExpert.setText((int) expert.getTarifHoraire() + " DT/h");

        // 7. تحديد لون مؤشر التوفر اخضر اذا متاح واحمر اذا غير متاح
        if (expert.isEstDisponible()) {
            imgDisponibilite.setImageResource(R.drawable.pastille_verte);
        } else {
            imgDisponibilite.setImageResource(R.drawable.pastille_rouge);
        }

        // 8. تطبيق القاعدة الشرطية اذا كان غير متاح والسعر اكبر قطعا من 50 دينار
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            itemRootLayout.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarifExpert.setTextColor(Color.RED);
            tvTarifExpert.setPaintFlags(tvTarifExpert.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 9. اعادة النمط الافتراضي في بقية الحالات
            itemRootLayout.setBackgroundColor(Color.TRANSPARENT);
            tvTarifExpert.setTextColor(Color.parseColor("#212121"));
            tvTarifExpert.setPaintFlags(tvTarifExpert.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        return rowView;
    }
}