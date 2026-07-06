package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Taksi' sinifi, 'Arac' soyut sinifindan miras alir.
public class Taksi extends Arac {

    // Kapsulleme kurali geregi taksinin anlik musteri durumu private tutulur.
    private String musteriDurumu; // "Musteri Var" veya "Musteri Yok"

    // Goersele harfiyen uyan Constructor (Yapici Metot)
    public Taksi(String plaka, int hiz, String konum, double enerjiTuketimi, String musteriDurumu) {
        // Ustad sinifin constructor'ini cagirarak ortak verileri gonderiyoruz.
        super(plaka, hiz, konum, enerjiTuketimi);
        this.musteriDurumu = musteriDurumu;
    } // Constructor sonu.

    // POLYMORPHISM: Enerji hesaplama formulunu taksiye gore eziyoruz.
    @Override
    public double enerjiHesapla() {
        return getHiz() * 0.18;
    } // 'enerjiHesapla' sonu.

    // GETTER VE SETTER METODLARI
    public String getMusteriDurumu() { 
        return musteriDurumu; 
    }
    
    public void setMusteriDurumu(String musteriDurumu) { 
        this.musteriDurumu = musteriDurumu; 
    }
} // 'Taksi' sinifinin en dis bitis parantezi.