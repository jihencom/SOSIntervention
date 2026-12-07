package com.example.sosintervention;

// 1. كلاس يمثل بيانات الخبير او الحرفي في حالات الطوارئ المنزلية
public class Expert {

        // 2. اسم الخبير او الحرفي
        private String nom;

        // 3. اختصاص التدخل مثل السباكة او قفل الابواب او الاتصالات
        private String specialite;

        // 4. السعر بالساعة بالدينار التونسي DT
        private double tarifHoraire;

        // 5. رقم الهاتف للاتصال السريع
        private String telephone;

        // 6. البريد الالكتروني لطلب عرض سعر
        private String email;

        // 7. احداثي العرض الجغرافي للخريطة
        private double latitude;

        // 8. احداثي الطول الجغرافي للخريطة
        private double longitude;

        // 9. حالة التوفر حاليا صحيح او خطا
        private boolean estDisponible;

        // 10. معرف صورة الايقونة في مجلد drawable
        private int iconeResId;

        // 11. منشئ الكلاس لتهيئة جميع خصائص الخبير دفعة واحدة
        public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                      String email, double latitude, double longitude,
                      boolean estDisponible, int iconeResId) {
            this.nom = nom;
            this.specialite = specialite;
            this.tarifHoraire = tarifHoraire;
            this.telephone = telephone;
            this.email = email;
            this.latitude = latitude;
            this.longitude = longitude;
            this.estDisponible = estDisponible;
            this.iconeResId = iconeResId;
        }

        // 12. دوال الجلب getters للوصول الى بيانات الخبير
        public String getNom() {
            return nom;
        }

        public String getSpecialite() {
            return specialite;
        }

        public double getTarifHoraire() {
            return tarifHoraire;
        }

        public String getTelephone() {
            return telephone;
        }

        public String getEmail() {
            return email;
        }

        public double getLatitude() {
            return latitude;
        }

        public double getLongitude() {
            return longitude;
        }

        public boolean isEstDisponible() {
            return estDisponible;
        }

        public int getIconeResId() {
            return iconeResId;
        }

        // 13. دوال التعديل setters لتحديث بيانات الخبير عند الحاجة
        public void setNom(String nom) {
            this.nom = nom;
        }

        public void setSpecialite(String specialite) {
            this.specialite = specialite;
        }

        public void setTarifHoraire(double tarifHoraire) {
            this.tarifHoraire = tarifHoraire;
        }

        public void setTelephone(String telephone) {
            this.telephone = telephone;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setLatitude(double latitude) {
            this.latitude = latitude;
        }

        public void setLongitude(double longitude) {
            this.longitude = longitude;
        }

        public void setEstDisponible(boolean estDisponible) {
            this.estDisponible = estDisponible;
        }

        public void setIconeResId(int iconeResId) {
            this.iconeResId = iconeResId;
        }
}



