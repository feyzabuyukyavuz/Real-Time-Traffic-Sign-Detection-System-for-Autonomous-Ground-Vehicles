package model; // Bu sinifin projenin 'model' paketi altında yer aldıgını belirtir.

// 'Belediye' sinifi, 'Bina' soyut sinifindan miras alir.
public class Belediye extends Bina {

    // Kapsulleme kurali geregi belediyenin sorumlu oldugu bolge private tutulur.
    private String hizmetBolgesi;

    // Constructor (Yapici Metot): Üst sınıfın ortak verilerini super ile baslatir ve kendi alanini kurar.
    public Belediye(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi, String hizmetBolgesi) {
        super(binaAdi, katSayisi, enerjiTuketimi, binaYasi);
        this.hizmetBolgesi = hizmetBolgesi;
    } // Constructor sonu.

    // POLYMORPHISM (Override): Soyut ustad siniftaki metodu belediye giderlerine gore eziyoruz.
    @Override
    public double aylikGiderHesapla() {
        // Belediye binalarinin kamu hizmeti masraflari kat sayisina ve hizmet bolgesine gore simule edilir.
        return (getKatSayisi() * 2000.0) + 1500.0;
    } // 'aylikGiderHesapla' sonu.

    // POLYMORPHISM (Override): Bilgi gosterme metodunu belediyeye gore ozellestiriyoruz.
    @Override
    public void bilgiGoster() {
        System.out.println("Belediye Binasi: " + getBinaAdi() + " | Hizmet Bolgesi: " + hizmetBolgesi);
    }

    // GETTER VE SETTER METODLARI
    public String getHizmetBolgesi() { 
        return hizmetBolgesi; 
    }

    public void setHizmetBolgesi(String hizmetBolgesi) { 
        this.hizmetBolgesi = hizmetBolgesi; 
    }
} // 'Belediye' sinifinin en dis bitis parantezi.