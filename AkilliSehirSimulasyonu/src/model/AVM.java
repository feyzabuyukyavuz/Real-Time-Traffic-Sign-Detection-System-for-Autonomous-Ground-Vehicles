package model; // Bu sinifin projenin 'model' paketi (klasoru) altinda yer aldigini belirtir.

// 'AVM' sinifi, 'Bina' soyut sinifndan miras alir (extends).
// Sehirdeki ticari merkezleri ve buralarin kendilerine has gider durumlarini simule eder.
public class AVM extends Bina {

    // Kapsulleme kurali geregi alisveris merkezindeki toplam magaza sayisi private olarak tanimlanmistir.
    private int magazaSayisi;

    // Alt sinif constructor'i: Olusturulan AVM nesnesinin ilk verilerini alir.
    public AVM(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi, int magazaSayisi) {
        // 'super' komutu, kalitim alinan ustad 'Bina' sinifinin constructor'ini cagirarak ortak verileri oraya gonderir.
        super(binaAdi, katSayisi, enerjiTuketimi, binaYasi);
        // AVM'ye has olan magaza sayisi bilgisini kendi private degiskenine kaydeder.
        this.magazaSayisi = magazaSayisi;
    } // Constructor metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki soyut 'aylikGiderHesapla' metodunu AVM sinifina gore dolduruyoruz.
    @Override
    public double aylikGiderHesapla() {
        // AVM'nin aylik buyuk giderini magaza sayisina ve kat sayisina bagli bir formulle hesaplayip dondurur.
        return (getKatSayisi() * 600.0) + (magazaSayisi * 200.0);
    } // 'aylikGiderHesapla' metodunun bitis parantezi.

    // POLYMORPHISM VE OVERRIDE: Ustad siniftaki 'bilgiGoster' metodunu ezerek AVM'nin verilerini bicimlendiririz.
    @Override
    public void bilgiGoster() {
        // Arayuz ekranlarinda listelenmek uzere AVM'nin adi, kat sayisi ve magaza sayisi bilgisini hazirlar.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // GETTER METODU: Dis siniflarin AVM'deki toplam magaza sayisini guvenli sekilde okumasini saglar.
    public int getMagazaSayisi() {
        // Mevcut magaza sayisi degerini tam sayi olarak geri dondurur.
        return magazaSayisi;
    } // 'getMagazaSayisi' metodunun bitis parantezi.

    // SETTER METODU: AVM'ye yeni dukkanlar acildiginda veya kapandiginda sayiyi guncellemeye yarar.
    public void setMagazaSayisi(int magazaSayisi) {
        // Yeni magaza sayisi bilgisini alarak private alana kaydeder.
        this.magazaSayisi = magazaSayisi;
    } // 'setMagazaSayisi' metodunun bitis parantezi.

} // 'AVM' sinifinin en dis bitis parantezi.