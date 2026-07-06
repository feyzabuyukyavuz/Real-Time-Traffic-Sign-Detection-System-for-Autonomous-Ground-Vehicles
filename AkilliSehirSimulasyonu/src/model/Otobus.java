package model; // Bu sinifin projenin 'model' paketi altinda yer aldigini belirtir.

// 'Otobus' sinifi, 'Arac' soyut sinifindan miras alir.
public class Otobus extends Arac {

    // Kapsulleme kurali geregi otobusun yolcu kapasitesi private tutulur.
    private int yolcuKapasitesi;

    // Sinif ismiyle birebir ayni olan kurucu metot
    public Otobus(String plaka, int hiz, String konum, double enerjiTuketimi, int yolcuKapasitesi) {
        // Ustad sinifin constructor'ini cagirarak ortak verileri gonderiyoruz.
        super(plaka, hiz, konum, enerjiTuketimi);
        this.yolcuKapasitesi = yolcuKapasitesi;
    } // Constructor sonu.

    // POLYMORPHISM: Enerji hesaplama formulunu otobuse gore eziyoruz.
    @Override
    public double enerjiHesapla() {
        // Otobus buyuk bir arac oldugu icin yakit katsayisi yuksektir.
        return getHiz() * 0.4; 
    } // 'enerjiHesapla' sonu.

    // GETTER METODU
    public int getYolcuKapasitesi() { 
        return yolcuKapasitesi; 
    }
    
    // SETTER METODU
    public void setYolcuKapasitesi(int yolcuKapasitesi) { 
        this.yolcuKapasitesi = yolcuKapasitesi; 
    }
} // 'Otobus' sinifinin en dis bitis parantezi.