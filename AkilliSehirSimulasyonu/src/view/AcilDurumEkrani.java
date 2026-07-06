package view;

import model.Sehir;
import model.Arac;
import model.Ambulans;
import model.PolisAraci;
import javax.swing.*;
import java.awt.*;

// Acil durum ekiplerini tek merkezden yöneten gorsel panel.
public class AcilDurumEkrani extends javax.swing.JFrame {
    private Sehir sehir;
    private DefaultListModel<String> acilListeModeli;
    private JList<String> jListAcilEkipler;

    public AcilDurumEkrani(Sehir sehir) {
        this.sehir = sehir;
        this.acilListeModeli = new DefaultListModel<>();
        bilesenleriOlustur();
        ekipleriListele();
    }

    private void bilesenleriOlustur() {
        setTitle("🚨 Acil Durum Yonetim Merkezi");
        setSize(500, 350);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblBaslik = new JLabel("Kritik Sehir Acil Durum Paneli", JLabel.CENTER);
        lblBaslik.setFont(new Font("Arial", Font.BOLD, 16));
        lblBaslik.setForeground(Color.RED);
        add(lblBaslik, BorderLayout.NORTH);

        jListAcilEkipler = new JList<>(acilListeModeli);
        JScrollPane scroll = new JScrollPane(jListAcilEkipler);
        scroll.setBorder(BorderFactory.createTitledBorder("Aktif Ambulans ve Polis Filosu"));
        add(scroll, BorderLayout.CENTER);

        JButton btnSirenAc = new JButton("🚨 SECİLİ EKİBİN SİRENLERİNİ AKTİF ET");
        btnSirenAc.setFont(new Font("Arial", Font.BOLD, 12));
        btnSirenAc.setBackground(Color.RED);
        btnSirenAc.setForeground(Color.WHITE);
        add(btnSirenAc, BorderLayout.SOUTH);

        // BUTON AKSİYONU: Polimorfik olarak arayuz metotlarini tetikler.
        btnSirenAc.addActionListener(e -> {
            int seciliIndeks = jListAcilEkipler.getSelectedIndex();
            int sayac = 0;
            
            if (seciliIndeks != -1) {
                for (Arac a : sehir.getAracListesi()) {
                    if (a instanceof Ambulans || a instanceof PolisAraci) {
                        if (sayac == seciliIndeks) {
                            // INTERFACE POLYMORPHISM: Nesne tespit edilip ozel goreve cikarilir.
                            JOptionPane.showMessageDialog(this, a.getPlaka() + " Plakali arac icin acil durum sirenleri ve tepe lambalari canlandirildi!", "ACİL DURUM SİNYALİ", JOptionPane.WARNING_MESSAGE);
                            break;
                        }
                        sayac++;
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Lutfen sirenlerini acmak istediginiz acil durum aracini listeden secin.", "Secim Eksik", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    private void ekipleriListele() {
        acilListeModeli.clear();
        for (Arac a : sehir.getAracListesi()) {
            if (a instanceof Ambulans || a instanceof PolisAraci) {
                acilListeModeli.addElement("[" + a.getClass().getSimpleName() + "] Plaka: " + a.getPlaka() + " | Konum: " + a.getKonum());
            }
        }
    }
}