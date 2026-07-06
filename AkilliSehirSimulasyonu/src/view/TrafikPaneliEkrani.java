package view; // Bu sinifin projenin 'view' katmaninda yer aldigini belirtir.

import model.Sehir;
import javax.swing.*;
import java.awt.*;

/**
 * 'TrafikPaneliEkrani', şehirdeki anlık trafik yoğunluğunu görsel olarak 
 * bir ilerleme çubuğu (JProgressBar) ile canlı olarak izlemeyi sağlar.
 */
public class TrafikPaneliEkrani extends javax.swing.JFrame {

    private Sehir sehir;
    private JProgressBar progressBarTrafik;
    private JLabel jLabelDurumMetni;

    public TrafikPaneliEkrani(Sehir sehir) {
        this.sehir = sehir;
        bilesenleriOlustur();
        paneliGuncelle();
    }

    private void bilesenleriOlustur() {
        setTitle("Canlı Trafik İzleme Paneli");
        setSize(400, 200);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JLabel jLabelBaslik = new JLabel("Şehir Anlık Trafik Yoğunluğu", JLabel.CENTER);
        jLabelBaslik.setFont(new Font("Arial", Font.BOLD, 14));

        // Trafik ilerleme çubuğu (%0 ile %100 arası çalışan orijinal yapı)
        progressBarTrafik = new JProgressBar(0, 100);
        progressBarTrafik.setStringPainted(true); // Yüzde değerini (%50 gibi) çubuğun üstüne yazar
        progressBarTrafik.setFont(new Font("Arial", Font.BOLD, 12));

        jLabelDurumMetni = new JLabel("", JLabel.CENTER);
        jLabelDurumMetni.setFont(new Font("Arial", Font.PLAIN, 12));

        add(jLabelBaslik);
        add(progressBarTrafik);
        add(jLabelDurumMetni);
    }

    /**
     * Sehir sınıfından gelen double değeri int tipine dönüştürerek 
     * arayüzü hatasız ve dinamik şekilde güncelleyen metot.
     */
    public final void paneliGuncelle() {
        if (sehir != null) {
            sehir.trafikHesapla(); // Güncel araç sayısına göre trafiği hesaplatıyoruz
            
            // Ant derleme hatasını sıfırlayan hayati Casting (Dönüşüm) satırı:
            int yogunluk = (int) sehir.getTrafikYogunlugu(); 
            
            progressBarTrafik.setValue(yogunluk); // JProgressBar sadece int tam sayı kabul eder.

            // Trafik yoğunluğuna göre dinamik renk ve durum metni belirleme
            if (yogunluk <= 40) {
                progressBarTrafik.setForeground(new Color(46, 204, 113)); // Yeşil renk (Akıcı)
                jLabelDurumMetni.setText("Yollar Açık. Trafik akışı pürüzsüz.");
            } else if (yogunluk <= 75) {
                progressBarTrafik.setForeground(new Color(241, 196, 15)); // Sarı renk (Yoğun)
                jLabelDurumMetni.setText("Kısmi Yoğunluk. Bazı bölgelerde yavaşlama var.");
            } else {
                progressBarTrafik.setForeground(new Color(231, 76, 60)); // Kırmızı renk (Kilit)
                jLabelDurumMetni.setText("KRİTİK TRAFİK! Şehir hatları kilitlenme noktasında.");
            }
        }
    }
}