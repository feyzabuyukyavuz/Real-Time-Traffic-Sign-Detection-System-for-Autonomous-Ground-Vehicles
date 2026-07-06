package model; // Sınıfın projenin 'model' katmanında yer aldığını belirtir.

import java.io.*;
import java.util.ArrayList;

/**
 * 'Sehir' sınıfı, simülasyonun tüm veri tabanını ve hesaplama motorunu tutar.
 * Akıllı Şehir mimarisindeki tüm araçları ve binaları listeler halinde yönetir.
 */
public class Sehir {

    private String sehirAd;
    private int nufus;
    private double trafikYogunlugu;
    private double toplamEnerjiTuketimi;

    // Şehirdeki aktif unsurları tutan dinamik listeler
    private ArrayList<Arac> aracListesi;
    private ArrayList<Bina> binaListesi;

    /**
     * Şehir Yapıcı Metodu (Constructor)
     */
    public Sehir(String sehirAd, int nufus) {
        this.sehirAd = sehirAd;
        this.nufus = nufus;
        this.trafikYogunlugu = 25.0; // Taban trafik yoğunluğu başlangıç değeri (%25)
        this.toplamEnerjiTuketimi = 100.0; // Taban enerji tüketimi başlangıç değeri (100.0)
        
        // Listeler boş kalıp NullPointerException fırlatmasın diye hafızada yer açıyoruz:
        this.aracListesi = new ArrayList<>();
        this.binaListesi = new ArrayList<>();
    }

    /**
     * Şehirdeki aktif araç sayısına göre trafik yoğunluğunu canlı hesaplayan metot.
     */
    public void trafikHesapla() {
        double tabanTrafik = 25.0; // Hiç araç yokkenki taban yoğunluk
        
        if (aracListesi != null && !aracListesi.isEmpty()) {
            // Eklenen her araç trafiği %5 oranında dinamik olarak yukarı taşır:
            double dinamikTrafik = tabanTrafik + (aracListesi.size() * 5.0);
            
            // Trafik yoğunluğu %100 sınırını aşamaz:
            if (dinamikTrafik > 100.0) {
                dinamikTrafik = 100.0;
            }
            this.trafikYogunlugu = dinamikTrafik;
        } else {
            this.trafikYogunlugu = tabanTrafik;
        }
    }

    /**
     * Şehirdeki tüm aktif binaların enerji tüketimlerini 
     * canlı olarak üst üste toplayan ve o inatçı 100.0 sınırını kıran dinamik metot.
     */
    public void enerjiTuketimiHesapla() {
        // Her hesaplamada eski toplamı sıfırlıyoruz ki üst üste katlanarak sonsuza gitmesin
        double yeniToplamEnerji = 0.0; 
        
        // Şehrin sokak lambaları, altyapı sabitleri gibi taban/sabit enerji tüketimi:
        double tabanEnerji = 100.0; 
        yeniToplamEnerji += tabanEnerji;

        // Şehirdeki bina listesi boş değilse tek tek dönüp tüketimlerini topluyoruz:
        if (binaListesi != null) {
            for (Bina bina : binaListesi) {
                // Her binanın (Ev, Fabrika, Hastane vb.) kendi içindeki tüketim miktarını ekliyoruz
                yeniToplamEnerji += bina.getEnerjiTuketimi(); 
            }
        }
        
        // Bulduğumuz gerçek dinamik sonucu şehrin ana değişkenine aktarıyoruz
        this.toplamEnerjiTuketimi = yeniToplamEnerji;
    }

    /**
     * Listeye yeni bir araç ekleyen ve trafiği anlık tetikleyen metot.
     */
    public void aracEkle(Arac arac) {
        if (aracListesi != null) {
            aracListesi.add(arac);
            trafikHesapla(); // Canlı hesaplamayı tetikler
        }
    }

    /**
     * Listeye yeni bir bina ekleyen ve enerjiyi anlık tetikleyen metot.
     */
    public void binaEkle(Bina bina) {
        if (binaListesi != null) {
            binaListesi.add(bina);
            enerjiTuketimiHesapla(); // Canlı hesaplamayı tetikler
        }
    }

    /**
     * Şehir verilerini txt dosyası olarak diske yazdıran fonksiyon (Kaydet Butonu İçin)
     */
    public void verileriDosyayaKaydet(String dosyaYolu) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dosyaYolu))) {
            writer.write("--- AKILLI SEHIR SIMULASYON VERILERI ---");
            writer.newLine();
            writer.write("Sehir Adi: " + sehirAd);
            writer.newLine();
            writer.write("Guncel Nufus: " + nufus);
            writer.newLine();
            writer.write("Trafik Yogunlugu: %" + trafikYogunlugu);
            writer.newLine();
            writer.write("Toplam Enerji Tuketimi: " + toplamEnerjiTuketimi + " birim");
            writer.newLine();
            writer.write("Aktif Arac Sayisi: " + (aracListesi != null ? aracListesi.size() : 0));
            writer.newLine();
            writer.write("Aktif Bina Sayisi: " + (binaListesi != null ? binaListesi.size() : 0));
        } catch (IOException e) {
            System.out.println("Dosya yazilirken bir hata olustu: " + e.getMessage());
        }
    }

    // GETTER VE SETTER METOTLARI (Arayüzlerin ve ekranların verilere erişimi için)
    public String getSehirAdi() { return sehirAd; }
    public void setSehirAdi(String sehirAd) { this.sehirAd = sehirAd; }

    public int getNufus() { return nufus; }
    public void setNufus(int nufus) { this.nufus = nufus; }

    public double getTrafikYogunlugu() { return trafikYogunlugu; }
    public double getToplamEnerjiTuketimi() { return toplamEnerjiTuketimi; }

    public ArrayList<Arac> getAracListesi() { return aracListesi; }
    public void setAracListesi(ArrayList<Arac> aracListesi) { this.aracListesi = aracListesi; }

    public ArrayList<Bina> getBinaListesi() { return binaListesi; }
    public void setBinaListesi(ArrayList<Bina> binaListesi) { this.binaListesi = binaListesi; }
}