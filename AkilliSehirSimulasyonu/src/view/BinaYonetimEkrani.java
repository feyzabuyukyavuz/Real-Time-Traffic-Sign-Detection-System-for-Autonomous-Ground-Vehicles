package view; // Bu sinifin projenin 'view' (görsel arayüz) paketi altinda oldugunu belirtir.

import model.Sehir; // Binalari sehrin merkezi listesine eklemek icin modele baglaniyoruz.
import model.Bina; // Listeleme yaparken ustad bina sinifinin referansini cagiriyoruz.
import model.Ev; 
import model.Hastane; 
import model.Okul; 
import model.Belediye; 
import model.AVM; 

import javax.swing.*; // Buton, Combo-Box ve Liste bilesenleri icin gerekli paket.
import java.awt.*; // Ekran yerlesim duzenleri icin gerekli paket.
import java.util.ArrayList; // Dinamik liste donguleri icin gerekli kütüphane.

// 'BinaYonetimEkrani' sinifi sehirdeki tum binalarin ekleme, listeleme ve enerji harcatma fonksiyonlarini yonetir.
public class BinaYonetimEkrani extends javax.swing.JFrame {

    // Binalari kaydedecegimiz merkezi sehir nesnesi referansi.
    private Sehir sehir;
    
    // Gorsel liste bileseninin dinamik veri modeli.
    private DefaultListModel<String> binaListeModeli;

    // Ekrandaki gorsel girdi bilesenleri.
    private JComboBox<String> jComboBoxBinaTuru;
    private JTextField jTextFieldBinaAdi;
    private JTextField jTextFieldKatSayisi;
    private JTextField jTextFieldBinaYasi;
    private JTextField jTextFieldEnerjiTuketimi;
    private JList<String> jListBinalar;

    // Parametreli Constructor: Yonetilecek sehir verisini alarak ekran bilesenlerini yukler.
    public BinaYonetimEkrani(Sehir sehir) {
        this.sehir = sehir;
        this.binaListeModeli = new DefaultListModel<>();
        bilesenleriOlustur();
        listeyiYenile(); // Eger dosyadan yuklenen binalar varsa ekranda canlandirir.
    } // Constructor sonu.

    // Ekran tasarimini ve butonlarin tiklama aksiyonlarini kuran ana metot.
    private void bilesenleriOlustur() {
        setTitle("Bina Yonetim Ekrani");
        setSize(550, 450);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); // Sadece bu pencereyi kapatir, ana ekran acik kalir.
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Ust Kisim: Veri giris alanlarinin yer aldigi panel.
        JPanel panelGiris = new JPanel(new GridLayout(5, 2, 5, 5));
        panelGiris.setBorder(BorderFactory.createTitledBorder("Yeni Bina Bilgileri"));

        panelGiris.add(new JLabel(" Bina Turu:"));
        String[] binaTurleri = {"Ev", "Hastane", "Okul", "Belediye", "AVM"};
        jComboBoxBinaTuru = new JComboBox<>(binaTurleri);
        panelGiris.add(jComboBoxBinaTuru);

        panelGiris.add(new JLabel(" Bina Adi:"));
        jTextFieldBinaAdi = new JTextField();
        panelGiris.add(jTextFieldBinaAdi);

        panelGiris.add(new JLabel(" Kat Sayisi:"));
        jTextFieldKatSayisi = new JTextField("1");
        panelGiris.add(jTextFieldKatSayisi);

        panelGiris.add(new JLabel(" Bina Yasi:"));
        jTextFieldBinaYasi = new JTextField("0");
        panelGiris.add(jTextFieldBinaYasi);

        panelGiris.add(new JLabel(" Enerji Tuketimi (Aylik):"));
        jTextFieldEnerjiTuketimi = new JTextField("20");
        panelGiris.add(jTextFieldEnerjiTuketimi);

        // Orta Kisim: Binalarin listelendigi buyuk kutu.
        jListBinalar = new JList<>(binaListeModeli);
        JScrollPane jScrollPane = new JScrollPane(jListBinalar);
        jScrollPane.setBorder(BorderFactory.createTitledBorder("Sehirdeki Mevcut Bina Ekosistemi"));

        // Alt Kisim: Yonetim butonlarinin yer aldigi panel.
        JPanel panelButonlar = new JPanel(new GridLayout(1, 2, 10, 10));
        JButton btnEkle = new JButton("Bina Ekle");
        JButton btnEnerjiHarca = new JButton("Tum Binalar Enerji Harcasın");

        panelButonlar.add(btnEkle);
        panelButonlar.add(btnEnerjiHarca);

        add(panelGiris, BorderLayout.NORTH);
        add(jScrollPane, BorderLayout.CENTER);
        add(panelButonlar, BorderLayout.SOUTH);

        // BUTON AKSİYONU: Bina Ekle butonuna basildiginda veri dogrulamali try-catch tetiklenir.
        btnEkle.addActionListener(e -> {
            // HATA YONETIMI (Try-Catch): Gecersiz girdi girişleri ve bos alanlar burada yakalanir.
            try {
                String binaAdi = jTextFieldBinaAdi.getText().trim();
                String katMetin = jTextFieldKatSayisi.getText().trim();
                String yasMetin = jTextFieldBinaYasi.getText().trim();
                String enerjiMetin = jTextFieldEnerjiTuketimi.getText().trim();

                // Kural 1: Bina adı alanı boş bırakılamaz.
                if (binaAdi.isEmpty()) {
                    throw new IllegalArgumentException("Bina adi alani kesinlikle bos birakilamaz!");
                }

                // Kural 2: Sayisal format dogrulamalari yapilir.
                int katSayisi = Integer.parseInt(katMetin);
                int binaYasi = Integer.parseInt(yasMetin);
                double enerjiTuketimi = Double.parseDouble(enerjiMetin);

                // Kural 3: Kat, yaş ve enerji degerleri negatif veya mantiksiz olamaz.
                if (katSayisi <= 0) {
                    throw new IllegalArgumentException("Bir binanin kat sayisi en az 1 olmalidir!");
                }
                if (binaYasi < 0 || enerjiTuketimi < 0) {
                    throw new IllegalArgumentException("Bina yasi veya enerji degeri negatif girilemez!");
                }

                String secilenTur = (String) jComboBoxBinaTuru.getSelectedItem();
                Bina yeniBina;

                // Polimorfizme uygun sekilde secilen bina turune gore alt somut nesne uretiliyor.
                if (secilenTur.equals("Ev")) {
                    yeniBina = new Ev(binaAdi, katSayisi, enerjiTuketimi, binaYasi, 4);
                } else if (secilenTur.equals("Hastane")) {
                    yeniBina = new Hastane(binaAdi, katSayisi, enerjiTuketimi, binaYasi, 200);
                } else if (secilenTur.equals("Okul")) {
                    yeniBina = new Okul(binaAdi, katSayisi, enerjiTuketimi, binaYasi, 500);
                } else if (secilenTur.equals("Belediye")) {
                    yeniBina = new Belediye(binaAdi, katSayisi, enerjiTuketimi, binaYasi, "Merkez");
                } else {
                    yeniBina = new AVM(binaAdi, katSayisi, enerjiTuketimi, binaYasi, 50);
                }

                // Olusturulan polimorfik bina nesnesi sehrin merkezi listesine eklenir.
                sehir.binaEkle(yeniBina);
                listeyiYenile(); // Tabloyu tazelemek icin cagrilir.

                // Girdi alanlari temizlenir.
                jTextFieldBinaAdi.setText("");
                jTextFieldKatSayisi.setText("1");
                jTextFieldBinaYasi.setText("0");

            } catch (NumberFormatException ex) {
                // Sayisal alanlara harf girilirse burasi yakalar.
                JOptionPane.showMessageDialog(this, "Kat, Yas ve Enerji alanlarina sadece gecerli sayilar girilmelidir!", "Girdi Hatasi", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                // Bizim firlattigimiz ozel veri kural ihlallerini burasi yakalar.
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Veri Dogrulama Hatasi", JOptionPane.WARNING_MESSAGE);
            }
        });

        // BUTON AKSİYONU: Tüm binalarin anlik enerji tuketim fonksiyonlarini tetikler.
        btnEnerjiHarca.addActionListener(e -> {
            ArrayList<Bina> binalar = sehir.getBinaListesi();
            if (binalar != null && !binalar.isEmpty()) {
                for (Bina b : binalar) {
                    b.enerjiHarca(); // Polimorfik metot tetiklenir (Polymorphism).
                }
                JOptionPane.showMessageDialog(this, "Tum binalar sehir ekosisteminde enerji harcamaya basladi!", "Enerji Akisi", JOptionPane.INFORMATION_MESSAGE);
                listeyiYenile();
            } else {
                JOptionPane.showMessageDialog(this, "Sehirde enerji harcayacak aktif bir bina bulunamadi.", "Uyari", JOptionPane.WARNING_MESSAGE);
            }
        });
    } // 'bilesenleriOlustur' sonu.

    // Modeldeki guncel binalari ekrandaki gorsel JList bilesenine doldurur.
    private void listeyiYenile() {
        binaListeModeli.clear();
        ArrayList<Bina> binalar = sehir.getBinaListesi();
        if (binalar != null) {
            for (Bina b : binalar) {
                binaListeModeli.addElement(b.getClass().getSimpleName() + " | Ad: " + b.getBinaAdi() + " | Kat: " + b.getKatSayisi() + " | Enerji Tüketimi: " + b.getEnerjiTuketimi() + " kWh");
            }
        }
    } // 'listeyiYenile' sonu.
} // Sınıf sonu.