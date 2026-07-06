package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Arac' soyut sınıfı, sehirdeki tum ulasım araclarının temel sablonudur.
public abstract class Arac {

    // Hocanın istedigi kapsulleme kuralı geregi tum degiskenler private tanımlanmıstır.
    private String plaka; // Aracın benzersiz plaka bilgisi
    private int hiz; // Aracın anlık hızı (Negatif girisler try-catch ile engellenecek)
    private String konum; // Aracın sehir haritasındaki anlık lokasyonu
    private double enerjiTuketimi; // Aracın anlık yakıt/enerji harcama katsayısı

    // Parametreli Constructor: Alt sınıflardan gelen temel arac verilerini baslatır.
    public Arac(String plaka, int hiz, String konum, double enerjiTuketimi) {
        // Bos plaka kontrolu gibi mantıksal dogrulamalar burada tetiklenebilir.
        this.plaka = plaka;
        this.hiz = hiz;
        this.konum = konum;
        this.enerjiTuketimi = enerjiTuketimi;
    } // Yapıcı metodun bitis parantezi.

    // METHOD OVERLOADING - SENARYO 1 (Birinci Hali): Parametresiz hareket etme.
    // Aracın standart bicimde hızlanmasını saglar.
    public void hareketEt() {
        this.hiz += 10; // Standart olarak hızı 10 birim artırır.
    } // 'hareketEt' metodunun bitis parantezi.

    // METHOD OVERLOADING - SENARYO 1 (Ikinci Hali): Parametreli hareket etme.
    // Aracın dısarıdan girilen ozel bir hız degerine ulasmasını saglar.
    public void hareketEt(int hedefHiz) {
        this.hiz = hedefHiz; // Hızı direkt olarak hedef degere esitler.
    } // 'hareketEt' overloaded metodunun bitis parantezi.

    // 'dur' metodu: Aracın simülasyonda anlık olarak durmasını saglar.
    public void dur() {
        this.hiz = 0; // Hız degerini sıfırlayarak aracı sabitler.
    } // 'dur' metodunun bitis parantezi.

    // SOYUT METOT: Her arac turu (Taksi, Otobus vb.) kendi enerji sarfiyatını buna gore ezmek (Override) zorundadır.
    public abstract double enerjiHesapla();

    // 'bilgiGoster' metodu: Arayuz ekranlarındaki tablolarda ve listelerde veri gostermek icin kullanılır.
    public void bilgiGoster() {
        // Alt sınıflar bu metodu ezerek kendilerine has verileri ilave edebilirler.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // GETTER VE SETTER METOTLARI: Kapsüllenmis verilere guvenli erisim saglar.
    public String getPlaka() {
        return plaka;
    } // 'getPlaka' bitisi.

    public void setPlaka(String plaka) {
        this.plaka = plaka;
    } // 'setPlaka' bitisi.

    public int getHiz() {
        return hiz;
    } // 'getHiz' bitisi.

    public void setHiz(int hiz) {
        this.hiz = hiz;
    } // 'setHiz' bitisi.

    public String getKonum() {
        return konum;
    } // 'getKonum' bitisi.

    public void setKonum(String konum) {
        this.konum = konum;
    } // 'setKonum' bitisi.

    public double getEnerjiTuketimi() {
        return enerjiTuketimi;
    } // 'getEnerjiTuketimi' bitisi.

    public void setEnerjiTuketimi(double enerjiTuketimi) {
        this.enerjiTuketimi = enerjiTuketimi;
    } // 'setEnerjiTuketimi' bitisi.

} // 'Arac' soyut sınıfının en dıs bitis parantezi.