package model;

import javax.swing.JOptionPane;

public class ElektrikliArac extends Arac implements SarjEdilebilir {

    private int pilYuzdesi; 

    // AracYonetimEkrani ile kusursuz eşleşen 5 parametreli yapıcı metot
    public ElektrikliArac(String plaka, int hiz, String konum, double enerjiTuketimi, int pilYuzdesi) {
        super(plaka, hiz, konum, enerjiTuketimi);
        this.pilYuzdesi = pilYuzdesi;
    }

    @Override
    public double enerjiHesapla() {
        return getHiz() * 0.15;
    }

    @Override
    public void hareketEt() {
        super.hareketEt(); 
        this.pilYuzdesi -= 25; // Her hareket ettiğinde pil seviyesi düşer
        
        if (this.pilYuzdesi < 0) {
            this.pilYuzdesi = 0;
        }
        dusukPilUyarisiVer();
    }

    @Override
    public void bilgiGoster() {
        // Üst sınıftan gelen soyut metot dolduruldu
    } 

    // INTERFACE METODU: Şarj etme yeteneği
    @Override
    public void sarjEt() {
        this.pilYuzdesi = 100;
        JOptionPane.showMessageDialog(null, getPlaka() + " plakalı elektrikli araç başarıyla ŞARJ EDİLDİ!\nBatarya Seviyesi: %100", "Şarj İstasyonu", JOptionPane.INFORMATION_MESSAGE);
    } 

    // INTERFACE METODU: Pil durumu göstergesi
    @Override
    public void pilDurumuGoster() {
        // Arayüz zorunluluğu için eklenmiştir
    }

    public String dusukPilUyarisiVer() {
        if (this.pilYuzdesi <= 20) {
            JOptionPane.showMessageDialog(null, 
                "DÜŞÜK BATARYA UYARISI!\n" + getPlaka() + " plakalı aracın pili kritik seviyede: %" + this.pilYuzdesi + "\nLütfen aracı şarj edin!", 
                "Kritik Güç Seviyesi", 
                JOptionPane.ERROR_MESSAGE);
            
            return "UYARI: " + getPlaka() + " plakali aracin bataryasi kritik seviyede!";
        }
        return "Batarya seviyesi normal.";
    } 

    public int getPilYuzdesi() { return pilYuzdesi; }
    public void setPilYuzdesi(int pilYuzdesi) { this.pilYuzdesi = pilYuzdesi; }
}