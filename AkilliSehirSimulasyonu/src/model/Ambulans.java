package model; // Bu sinifin projenin 'model' paketi (klasoru) altinda yer aldigini belirtir.

// 'Ambulans' sinifi, 'Arac' soyut sinifindan miras alir (extends) ve 'AcilDurumMudahaleci' arayuzunu uygular (implements).
// Boylece hem bir ulasim araci olur hem de acil durumlara hayati mudahale yeteneklerini kazanir.
public class Ambulans extends Arac implements AcilDurumMudahaleci {

    // Kapsulleme kurali geregi ambulansin hasta tasiyip tasimadigi private olarak tanimlanmistir.
    private boolean hastaVarMi;

    // Alt sinif constructor'i: Olusturulan ambulansin ilk verilerini baslatir.
    public Ambulans(String plaka, int hiz, String konum, double enerjiTuketimi, boolean hastaVarMi) {
        // 'super' komutu, kalitim alinan ustad 'Arac' sinifinin constructor'ini cagirarak ortak verileri usta gonderir.
        super(plaka, hiz, konum, enerjiTuketimi);
        // Ambulansa has olan anlik hasta durum bilgisini kendi private degiskenine kaydeder.
        this.hastaVarMi = hastaVarMi;
    } // Constructor metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki soyut 'enerjiHesapla' metodunu ambulans sinifina gore eziyoruz.
    @Override
    public double enerjiHesapla() {
        // Ambulansin hizina gore anlik enerji/yakit tuketim miktarini hesaplayip dondurur.
        return getHiz() * 0.25;
    } // 'enerjiHesapla' metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki 'bilgiGoster' metodunu ezerek ambulans verilerini bicimlendiririz.
    @Override
    public void bilgiGoster() {
        // Arayuz ekranlarinda listelenmek uzere ambulansin plaka, konum ve hasta durumunu hazirlar.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // INTERFACE METODU: 'AcilDurumMudahaleci' arayuzunden gelen 'mudahaleEt' metodunun icini dolduruyoruz.
    @Override
    public void mudahaleEt(String olayAdi, String olayKonumu) {
        // Ambulans gelen ihbara gore olay yerine sevk edilir ve hizi artirilir.
        setKonum(olayKonumu);
        setHiz(80); // Acil vaka oldugu icin ambulans hizlanir.
    } // 'mudahaleEt' metodunun bitis parantezi.

    // INTERFACE METODU: 'AcilDurumMudahaleci' arayuzunden gelen 'sirenAc' metodunun icini dolduruyoruz.
    @Override
    public void sirenAc() {
        // Trafikte gecis ustunlugu saglamak adina gorsel veya metinsel uyari tetiklenir.
    } // 'sirenAc' metodunun bitis parantezi.

    // GETTER METODU: Dis siniflarin ambulansin icinde hasta olup olmadigini guvenli sekilde okumasini saglar.
    public boolean isHastaVarMi() {
        // Mevcut hasta durumunu dogru veya yanlis (true/false) olarak geri dondurur.
        return hastaVarMi;
    } // 'isHastaVarMi' metodunun bitis parantezi.

    // SETTER METODU: Ambulansa hasta alindiginda veya hastaneye birakildiginda durumu gunceller.
    public void setHastaVarMi(boolean hastaVarMi) {
        // Yeni hasta durum bilgisini alarak private alana kaydeder.
        this.hastaVarMi = hastaVarMi;
    } // 'setHastaVarMi' metodunun bitis parantezi.

} // 'Ambulans' sinifinin en dis bitis parantezi.