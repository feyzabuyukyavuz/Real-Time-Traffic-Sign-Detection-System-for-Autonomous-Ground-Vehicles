package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Vatandas' sınıfı, akıllı sehir simülasyonundaki sivil insanları temsil eder.
public class Vatandas {

    // Kapsulleme kuralları geregi tum kisisel bilgiler private tutulmaktadır.
    private String ad; // Vatandasın adı ve soyadı
    private int yas; // Vatandasın yası
    private String meslek; // Vatandasın sehirdeki isi/meslegi
    private String konum; // Vatandasın sehir haritasındaki anlık yeri

    // Parametreli Constructor: Yeni bir vatandas nesnesi olusturulurken kimlik bilgilerini baslatır.
    public Vatandas(String ad, int yas, String meslek, String konum) {
        this.ad = ad;
        this.yas = yas;
        this.meslek = meslek;
        this.konum = konum;
    } // Constructor sonu.

    // Vatandasın ise gitme davranısını simüle eden metod.
    public void iseGit() {
        this.konum = "Is Yeri";
    } // 'iseGit' sonu.

    // Vatandasın mesai bitimi meskenine donmesini simüle eden metod.
    public void eveDon() {
        this.konum = "Ev";
    } // 'eveDon' sonu.

    // Vatandasın sehirde toplu tasıma araclarını tercih ettigini simüle eden metod.
    public void topluTasimaKullan() {
        this.konum = "Otobus Duragı";
    } // 'topluTasimaKullan' sonu.

    // GETTER VE SETTER METODLARI
    public String getAd() {
        return ad;
    } // 'getAd' sonu.

    public void setAd(String ad) {
        this.ad = ad;
    } // 'setAd' sonu.

    public int getYas() {
        return yas;
    } // 'getYas' sonu.

    public void setYas(int yas) {
        this.yas = yas;
    } // 'setYas' sonu.

    public String getMeslek() {
        return meslek;
    } // 'getMeslek' sonu.

    public void setMeslek(String meslek) {
        this.meslek = meslek;
    } // 'setMeslek' sonu.

    public String getKonum() {
        return konum;
    } // 'getKonum' sonu.

    public void setKonum(String konum) {
        this.konum = konum;
    } // 'setKonum' sonu.

} // 'Vatandas' sınıfının en dıs bitis parantezi.