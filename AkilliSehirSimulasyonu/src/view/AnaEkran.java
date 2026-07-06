package view; // Bu sinifin projenin 'view' katmaninda yer aldigini belirtir.

import model.Sehir; // Model katmanindaki Sehir verilerine ulasmak icin.
import javax.swing.*; // Buton, etiket ve pencereler gibi tüm Java Swing bileşenleri için.
import java.awt.*; // Düzen yöneticileri (BorderLayout, GridLayout) için.
import java.awt.event.WindowAdapter; // Alt pencerelerin kapanma olayını dinlemek için.
import java.awt.event.WindowEvent; // Pencere olayları için.
import java.util.Random; // İlk açılışta rastgele nüfus değeri üretmek için.

/**
 * 'AnaEkran' sınıfı, akıllı şehir simülasyonunun ana kumanda merkezidir.
 * Girdiğiniz araç ve bina değerlerine göre anlık olarak canlı güncellenir.
 */
public class AnaEkran extends javax.swing.JFrame {

    private Sehir sehir; // Şehrin dinamik verilerini tutan model referansı.

    private JLabel jLabelSehirAdi;
    private JLabel jLabelNufus;
    private JLabel jLabelTrafik;
    private JLabel jLabelEnerji;

    private AracYonetimEkrani aracEkrani; 

    public AnaEkran(Sehir sehir) {
        this.sehir = sehir;
        bilesenleriHazirla();
        ekraniGuncelle(); // Açılışta dinamik hesaplamaları tetikler.
    } 

    private void bilesenleriHazirla() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Akilli Sehir Simulasyonu - Ana Ekran");
        setSize(500, 450);
        setLocationRelativeTo(null); // Ekranı monitörün merkezine hizalar.
        setLayout(new BorderLayout(10, 10));

        // Üst Bilgilendirme Paneli
        JPanel panelDurum = new JPanel(new GridLayout(5, 1, 5, 5));
        panelDurum.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel jLabelBaslik = new JLabel("Akilli Sehir Simulasyonu", JLabel.CENTER);
        jLabelBaslik.setFont(new Font("Arial", Font.BOLD, 18));
        
        jLabelSehirAdi = new JLabel();
        jLabelNufus = new JLabel();
        jLabelTrafik = new JLabel();
        jLabelEnerji = new JLabel();

        panelDurum.add(jLabelBaslik);
        panelDurum.add(jLabelSehirAdi);
        panelDurum.add(jLabelNufus);
        panelDurum.add(jLabelTrafik);
        panelDurum.add(jLabelEnerji);

        // Alt Buton Paneli
        JPanel panelButonlar = new JPanel(new GridLayout(3, 2, 10, 10));
        panelButonlar.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        JButton btnAracYonetim = new JButton("Arac Yonetimi");
        JButton btnBinaYonetim = new JButton("Bina Yonetimi");
        JButton btnAcilDurum = new JButton("Acil Durum Paneli");
        JButton btnTrafikPaneli = new JButton("Trafik Paneli");
        JButton btnKaydet = new JButton("Kaydet");
        JButton btnYenile = new JButton("Yenile");

        panelButonlar.add(btnAracYonetim);
        panelButonlar.add(btnBinaYonetim);
        panelButonlar.add(btnAcilDurum);
        panelButonlar.add(btnTrafikPaneli);
        panelButonlar.add(btnKaydet);
        panelButonlar.add(btnYenile);

        add(panelDurum, BorderLayout.CENTER);
        add(panelButonlar, BorderLayout.SOUTH);

        // 🚗 ARAÇ YÖNETİM BUTONU AKSİYONU: Kapatıldığı an trafiği ve enerjiyi canlı günceller!
        btnAracYonetim.addActionListener(e -> {
            if (aracEkrani == null) {
                aracEkrani = new AracYonetimEkrani(sehir);
                aracEkrani.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        ekraniGuncelle(); // Araç ekranı kapatılınca ana ekranı hemen tazeler!
                        aracEkrani = null; 
                    }
                });
            }
            aracEkrani.setVisible(true);
        });

        // 🏢 BİNA YÖNETİM BUTONU AKSİYONU: Kapatıldığı an toplam enerjiyi ana ekrana yansıtır!
        btnBinaYonetim.addActionListener(e -> {
            BinaYonetimEkrani binaEkrani = new BinaYonetimEkrani(sehir);
            binaEkrani.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    ekraniGuncelle(); // Bina ekranı kapatılınca enerji kullanımını hemen tazeler!
                }
            });
            binaEkrani.setVisible(true);
        });

        // ACİL DURUM PANELİ AKSİYONU
        btnAcilDurum.addActionListener(e -> new AcilDurumEkrani(sehir).setVisible(true));

        // TRAFİK PANELİ AKSİYONU
        btnTrafikPaneli.addActionListener(e -> new TrafikPaneliEkrani(sehir).setVisible(true));

        // KAYDET BUTONU AKSİYONU
        btnKaydet.addActionListener(e -> {
            JFileChooser dosyaSecici = new JFileChooser();
            dosyaSecici.setDialogTitle("Şehir Verilerini İndir");
            dosyaSecici.setSelectedFile(new java.io.File("sehir_verileri.txt"));
            
            int kullanıcıSecimi = dosyaSecici.showSaveDialog(this);
            if (kullanıcıSecimi == JFileChooser.APPROVE_OPTION) {
                java.io.File kaydedilecekDosya = dosyaSecici.getSelectedFile();
                sehir.verileriDosyayaKaydet(kaydedilecekDosya.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Şehir verileri başarıyla indirildi!", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // YENİLE BUTONU AKSİYONU
        btnYenile.addActionListener(e -> {
            ekraniGuncelle();
            JOptionPane.showMessageDialog(
                    this, 
                    "Şehir durumu ve girdiğiniz verilere göre tüm değerler güncellendi!", 
                    "Simülasyon Güncellendi", 
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    } 

    /**
     * Girdiğiniz değerlere göre Sehir sınıfındaki formülleri çalıştırıp arayüze basan hayati metot.
     */
    public void ekraniGuncelle() {
        try {
            sehir.trafikHesapla(); // Girilen araç sayısına göre trafiği baştan hesaplar
            sehir.enerjiTuketimiHesapla(); // Girilen binalara göre toplam enerjiyi üst üste toplar
            
            // Ekran metinlerini modeldeki gerçek dinamik değerlerle eşitliyoruz:
            jLabelSehirAdi.setText("Şehir adı: " + sehir.getSehirAdi());
            jLabelNufus.setText("Nufus: " + sehir.getNufus());
            jLabelTrafik.setText("Trafik yogunlugu: %" + sehir.getTrafikYogunlugu());
            jLabelEnerji.setText("Toplam enerji kullanimi: " + sehir.getToplamEnerjiTuketimi() + " birim");
        } catch (Exception ex) {
            // Boş referans koruması
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            Random rastgele = new Random();
            int rastgeleNufus = 1000000 + rastgele.nextInt(15000000);
            Sehir varsayilanSehir = new Sehir("Istanbul Akilli Sehir", rastgeleNufus);
            new AnaEkran(varsayilanSehir).setVisible(true);
        });
    } 
}