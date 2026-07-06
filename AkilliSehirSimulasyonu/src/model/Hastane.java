package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Hastane' sinifi, 'Bina' soyut sinifindan miras alir.
public class Hastane extends Bina {

    // Kapsulleme kurali geregi hastanenin yatak kapasitesi private tutulur.
    private int yatakKapasitesi;

    // Constructor (Yapici Metot): Üst sınıfın verilerini super ile baslatir ve kendi alanini kurar.
    public Hastane(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi, int yatakKapasitesi) {
        super(binaAdi, katSayisi, enerjiTuketimi, binaYasi);
        this.yatakKapasitesi = yatakKapasitesi;
    } // Constructor sonu.

    // POLYMORPHISM (Override): Soyut ustad siniftaki metodu hastane giderlerine gore eziyoruz.
    @Override
    public double aylikGiderHesapla() {
        // Hastanelerin aylik gideri yatak kapasitesi ve tibbi cihazlar nedeniyle yuksek simule edilir.
        return (getKatSayisi() * 1200.0) + (yatakKapasitesi * 350.0);
    } // 'aylikGiderHesapla' sonu.

    // POLYMORPHISM (Override): Bilgi gosterme metodunu hastaneye gore ozellestiriyoruz.
    @Override
    public void bilgiGoster() {
        System.out.println("Hastane Adi: " + getBinaAdi() + " | Yatak Kapasitesi: " + yatakKapasitesi);
    }

    // GETTER VE SETTER METODLARI
    public int getYatakKapasitesi() { 
        return yatakKapasitesi; 
    }

    public void setYatakKapasitesi(int yatakKapasitesi) { 
        this.yatakKapasitesi = yatakKapasitesi; 
    }
} // 'Hastane' sinifinin en dis bitis parantezi.