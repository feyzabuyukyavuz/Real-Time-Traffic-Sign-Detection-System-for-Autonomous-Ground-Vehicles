package view; // Bu sinifin projenin 'view' katmaninda yer aldigini belirtir.

import model.Sehir;
import model.Arac;
import model.Taksi;
import model.Otobus;
import model.Ambulans;
import model.PolisAraci;
import model.ElektrikliArac; // Elektrikli araç modelimizi pürüzsüz dahil ediyoruz

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList; // Navigator uyarısını silen hayati kütüphane!

/**
 * 'AracYonetimEkrani' araç kayıt, silme, hareket ettirme ve şarj işlemlerini yönetir.
 */
public class AracYonetimEkrani extends javax.swing.JFrame {

    private Sehir sehir;
    private DefaultListModel<String> aracListeModeli;

    private JComboBox<String> jComboBoxAracTuru;
    private JTextField jTextFieldPlaka;
    private JTextField jTextFieldKonum;
    private JList<String> jListAraclar;

    public AracYonetimEkrani(Sehir sehir) {
        this.sehir = sehir;
        this.aracListeModeli = new DefaultListModel<>();
        bilesenleriOlustur();
        listeyiYenile();
    }

    private void bilesenleriOlustur() {
        setTitle("Araç Yönetim Paneli");
        setSize(550, 450);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Giriş Alanları Paneli
        JPanel panelGiris = new JPanel(new GridLayout(4, 2, 5, 5));
        panelGiris.setBorder(BorderFactory.createTitledBorder("Yeni Araç Kayıt Bilgileri"));

        panelGiris.add(new JLabel(" Araç Türü:"));
        String[] aracTurleri = {"Taksi", "Otobus", "Ambulans", "PolisAraci", "ElektrikliArac"};
        jComboBoxAracTuru = new JComboBox<>(aracTurleri);
        panelGiris.add(jComboBoxAracTuru);

        panelGiris.add(new JLabel(" Araç Plakası:"));
        jTextFieldPlaka = new JTextField();
        panelGiris.add(jTextFieldPlaka);

        panelGiris.add(new JLabel(" Başlangıç Konumu:"));
        jTextFieldKonum = new JTextField("Merkez");
        panelGiris.add(jTextFieldKonum);

        jListAraclar = new JList<>(aracListeModeli);
        JScrollPane jScrollPane = new JScrollPane(jListAraclar);
        jScrollPane.setBorder(BorderFactory.createTitledBorder("Şehir Trafiğindeki Aktif Araçlar"));

        // Alt Fonksiyon Barı (4 Buton nizamı: Ekle, Sil, Hareket Ettir, Şarj Et)
        JPanel panelButonlar = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btnEkle = new JButton("Araç Ekle");
        JButton btnSil = new JButton("Aracı Sil");
        JButton btnHareketEt = new JButton("Hareket Ettir");
        JButton btnSarjEt = new JButton("Şarj Et");

        panelButonlar.add(btnEkle);
        panelButonlar.add(btnSil);
        panelButonlar.add(btnHareketEt);
        panelButonlar.add(btnSarjEt);

        add(panelGiris, BorderLayout.NORTH);
        add(jScrollPane, BorderLayout.CENTER);
        add(panelButonlar, BorderLayout.SOUTH);

        // ARAÇ EKLE BUTONU AKSİYONU
        btnEkle.addActionListener(e -> {
            try {
                String plaka = jTextFieldPlaka.getText().trim();
                String konum = jTextFieldKonum.getText().trim();

                if (plaka.isEmpty() || konum.isEmpty()) {
                    throw new IllegalArgumentException("Plaka ve Konum alanları boş bırakılamaz!");
                }

                String secilenTur = (String) jComboBoxAracTuru.getSelectedItem();
                Arac yeniArac;

                // Sınıflarınızın orijinal 5 parametreli kurucu (constructor) yapılarına tam oturtulmuş alan:
                if (secilenTur.equals("Taksi")) {
                    yeniArac = new Taksi(plaka, 0, konum, 8.0, "Sarı");
                } else if (secilenTur.equals("Otobus")) {
                    yeniArac = new Otobus(plaka, 0, konum, 22.15, 50);
                } else if (secilenTur.equals("Ambulans")) {
                    yeniArac = new Ambulans(plaka, 0, konum, 14.0, true);
                } else if (secilenTur.equals("PolisAraci")) {
                    // NetBeans logundaki "String cannot be converted to boolean" hatasını çözmek için 'true' yapıldı!
                    yeniArac = new PolisAraci(plaka, 0, konum, 12.0, true); 
                } else {
                    // ElektrikliArac için 5 parametreli kusursuz tam eşleşme satırı:
                    yeniArac = new ElektrikliArac(plaka, 0, konum, 6.0, 100);
                }

                sehir.aracEkle(yeniArac);
                listeyiYenile();

                jTextFieldPlaka.setText("");
                jTextFieldKonum.setText("Merkez");

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Girdi Hatası", JOptionPane.WARNING_MESSAGE);
            }
        });

        // ARAÇ SİL BUTONU AKSİYONU (Seçim uyarılı)
        btnSil.addActionListener(e -> {
            int seciliIndeks = jListAraclar.getSelectedIndex();
            if (seciliIndeks != -1) {
                sehir.getAracListesi().remove(seciliIndeks);
                sehir.trafikHesapla(); 
                listeyiYenile();
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen silmek istediğiniz aracı listeden seçin.", "Seçim Eksik", JOptionPane.WARNING_MESSAGE);
            }
        });

        // HAREKET ETTİR BUTONU AKSİYONU (Seçim uyarılı)
        btnHareketEt.addActionListener(e -> {
            int seciliIndeks = jListAraclar.getSelectedIndex();
            ArrayList<Arac> liste = sehir.getAracListesi();
            
            if (seciliIndeks != -1 && liste != null) {
                liste.get(seciliIndeks).hareketEt(); 
                listeyiYenile(); // Hız artışını ve bataryadaki %25 düşüşü listeye yansıtır.
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen hareket ettirmek istediğiniz aracı listeden seçin.", "Seçim Eksik", JOptionPane.WARNING_MESSAGE);
            }
        });

        // ŞARJ ET BUTONU AKSİYONU (Seçim uyarılı polimorfik istasyon)
        btnSarjEt.addActionListener(e -> {
            int seciliIndeks = jListAraclar.getSelectedIndex();
            ArrayList<Arac> liste = sehir.getAracListesi();
            
            if (seciliIndeks != -1 && liste != null) {
                Arac secilenArac = liste.get(seciliIndeks);
                
                // Seçilen araç gerçekten bir ElektrikliArac mı kontrolü (Polimorfizm)
                if (secilenArac instanceof ElektrikliArac) {
                    ((ElektrikliArac) secilenArac).sarjEt(); // Pili %100 yapar.
                    listeyiYenile(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Sadece Elektrikli Araçlar şarj edilebilir!", "Geçersiz İşlem", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen şarj etmek istediğiniz elektrikli aracı listeden seçin.", "Seçim Eksik", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    /**
     * JList içeriğini tazeleyen ve elektrikli araçların bataryalarını anlık ekrana basan güvenli metot.
     */
    public void listeyiYenile() {
        aracListeModeli.clear();
        ArrayList<Arac> araclar = sehir.getAracListesi();
        if (araclar != null) {
            for (Arac a : araclar) {
                String pilBilgisi = "";
                if (a instanceof ElektrikliArac) {
                    pilBilgisi = " | Batarya: %" + ((ElektrikliArac) a).getPilYuzdesi();
                }
                aracListeModeli.addElement(a.getClass().getSimpleName() + " | Plaka: " + a.getPlaka() + " | Konum: " + a.getKonum() + " | Hız: " + a.getHiz() + " km/h" + pilBilgisi);
            }
        }
    }
}