package model; // Bu sinifin projenin 'model' paketi (klasoru) altinda yer aldigini belirtir.

// 'PolisAraci' sinifi, 'Arac' soyut sinifindan miras alir (extends) ve 'AcilDurumMudahaleci' arayuzunu uygular (implements).
// Sehir guvenligini saglamak ve olaylara hizli mudahale etmekle gorevlidir.
public class PolisAraci extends Arac implements AcilDurumMudahaleci {

    // Kapsulleme kurali geregi polis aracinin o an devriyede olup olmadigi private tutulur.
    private boolean devriyedeMi;

    // Alt sinif constructor'i: Olusturulan polis aracinin ilk verilerini baslatir.
    public PolisAraci(String plaka, int hiz, String konum, double enerjiTuketimi, boolean devriyedeMi) {
        // 'super' komutu, ustad 'Arac' sinifinin constructor'ini cagirarak ortak verileri usta gonderir.
        super(plaka, hiz, konum, TrackTuketimi(enerjiTuketimi));
        this.devriyedeMi = devriyedeMi;
    } // Constructor metodunun bitis parantezi.

    // Kodun anlik enerji tuketim degeri icin yardimci ic metot
    private static double TrackTuketimi(double val) {
        return val;
    }

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki soyut 'enerjiHesapla' metodunu polis aracina gore eziyoruz.
    @Override
    public double enerjiHesapla() {
        // Polis aracinin hizina gore anlik enerji/yakit tuketim miktarini dondurur.
        return getHiz() * 0.22;
    } // 'enerjiHesapla' metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki 'bilgiGoster' metodunu ezerek polis aracinin verilerini bicimlendiririz.
    @Override
    public void bilgiGoster() {
        // Arayuz ekranlarinda listelenmek uzere polis aracinin verilerini hazirlar.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // INTERFACE METODU: 'AcilDurumMudahaleci' arayuzunden gelen 'mudahaleEt' metodunun icini dolduruyoruz.
    @Override
    public void mudahaleEt(String olayAdi, String olayKonumu) {
        // Olay (hirsizlik, kaza vb.) ihbari geldiginde polis araci o konuma sevk edilir ve hizlanir.
        setKonum(olayKonumu);
        setHiz(90); // Acil asayis vakasi oldugu icin hiz yukseltilir.
        this.devriyedeMi = false; // Devriye durumundan cikip olaya odaklanir.
    } // 'mudahaleEt' metodunun bitis parantezi.

    // INTERFACE METODU: 'AcilDurumMudahaleci' arayuzunden gelen 'sirenAc' metodunun icini dolduruyoruz.
    @Override
    public void sirenAc() {
        // Olay yerine giderken trafikte ustunluk saglamak adina siren uyarisi tetiklenir.
    } // 'sirenAc' metodunun bitis parantezi.

    // GETTER METODU: Aracın o an devriye gezip gezmedigini okur.
    public boolean isDevriyedeMi() {
        return devriyedeMi;
    } // 'isDevriyedeMi' metodunun bitis parantezi.

    // SETTER METODU: Polis aracinin gorev durumunu degistirir.
    public void setDevriyedeMi(boolean devriyedeMi) {
        this.devriyedeMi = devriyedeMi;
    } // 'setDevriyedeMi' metodunun bitis parantezi.

} // 'PolisAraci' sinifinin en dis bitis parantezi.