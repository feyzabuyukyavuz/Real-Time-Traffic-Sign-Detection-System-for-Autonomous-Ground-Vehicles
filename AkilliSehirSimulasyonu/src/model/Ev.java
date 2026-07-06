package model; // Bu sinifin projenin 'model' paketi (klasoru) altinda yer aldigini belirtir.

// 'Ev' sinifi, 'Bina' soyut sinifindan miras alir (extends).
// Sehirdeki konut yapilarini ve buralarin kendilerine has gider durumlarini simule eder.
public class Ev extends Bina {

    // Kapsulleme kurali geregi evde yasayan kisi sayisi private olarak tanimlanmistir.
    private int haneNufusu;

    // Alt sinif constructor'i: Olusturulan ev nesnesinin ilk verilerini alir.
    public Ev(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi, int haneNufusu) {
        // 'super' komutu, kalitim alinan ustad 'Bina' sinifinin constructor'ini cagirarak ortak verileri oraya gonderir.
        super(binaAdi, katSayisi, enerjiTuketimi, binaYasi);
        // Eve has olan nufus bilgisini kendi private degiskenine kaydeder.
        this.haneNufusu = haneNufusu;
    } // Constructor metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki soyut 'aylikGiderHesapla' metodunu ev sinifina gore dolduruyoruz.
    @Override
    public double aylikGiderHesapla() {
        // Evin aylik giderini hane nufusuna ve kat sayisina bagli bir formulle hesaplayip dondurur.
        return (getKatSayisi() * 120.0) + (haneNufusu * 85.0);
    } // 'aylikGiderHesapla' metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki 'bilgiGoster' metodunu ezerek evin verilerini bicimlendiririz.
    @Override
    public void bilgiGoster() {
        // Arayuz ekranlarinda listelenmek uzere evin adi, kat sayisi, nufusu ve gider bilgisini hazirlar.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // GETTER METODU: Dis siniflarin evde kac kisinin yasadigini guvenli sekilde okumasini saglar.
    public int getHaneNufusu() {
        // Evdeki hane nufusu degerini tam sayi olarak geri dondurur.
        return haneNufusu;
    } // 'getHaneNufusu' metodunun bitis parantezi.

    // SETTER METODU: Eve yeni birileri tasindiginda nufus bilgisini guncellemeye yarar.
    public void setHaneNufusu(int haneNufusu) {
        // Yeni nufus bilgisini alarak private alana kaydeder.
        this.haneNufusu = haneNufusu;
    } // 'setHaneNufusu' metodunun bitis parantezi.

} // 'Ev' sinifinin en dis bitis parantezi.