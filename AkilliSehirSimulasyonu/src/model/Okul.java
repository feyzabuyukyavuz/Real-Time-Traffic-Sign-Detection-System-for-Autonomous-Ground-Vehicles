package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Okul' sinifi, 'Bina' soyut sinifindan miras alir.
public class Okul extends Bina {

    // Kapsulleme kurali geregi okulun toplam ogrenci sayisi private tutulur.
    private int ogrenciSayisi;

    // Constructor (Yapici Metot): Üst sınıfın verilerini super ile baslatir ve ogrenci sayisini kurar.
    public Okul(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi, int ogrenciSayisi) {
        super(binaAdi, katSayisi, enerjiTuketimi, binaYasi);
        this.ogrenciSayisi = ogrenciSayisi;
    } // Constructor sonu.

    // POLYMORPHISM (Override): Soyut ustad siniftaki metodu okul giderlerine gore eziyoruz.
    @Override
    public double aylikGiderHesapla() {
        // Okullarin aylik gideri kat sayısı ve ogrenci basina dusen masraflarla simule edilir.
        return (getKatSayisi() * 500.0) + (ogrenciSayisi * 45.0);
    } // 'aylikGiderHesapla' sonu.

    // POLYMORPHISM (Override): Bilgi gosterme metodunu okula gore ozellestiriyoruz.
    @Override
    public void bilgiGoster() {
        System.out.println("Okul Adi: " + getBinaAdi() + " | Ogrenci Sayisi: " + ogrenciSayisi);
    }

    // GETTER VE SETTER METODLARI
    public int getOgrenciSayisi() { 
        return ogrenciSayisi; 
    }

    public void setOgrenciSayisi(int ogrenciSayisi) { 
        this.ogrenciSayisi = ogrenciSayisi; 
    }
} // 'Okul' sinifinin en dis bitis parantezi.