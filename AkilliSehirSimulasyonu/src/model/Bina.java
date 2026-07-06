package model; // Bu sinifin projenin 'model' paketi (klasoru) altinda yer aldigini belirtir.

// 'public abstract class Bina' ifadesi, bu sinifin soyut bir temel sinif oldugunu bildirir.
// Tıpkı Arac sinifi gibi, bundan da direkt nesne uretilemez, sadece alt bina turlerine sablon olur.
public abstract class Bina {

    // Kapsulleme (Encapsulation) kurali geregi tum degiskenler private olarak tanimlanmistir.
    // Bu degiskenlere sadece bu sinif icindeki getter ve setter metotlari ile erisilebilir.
    private String binaAdi; // Binanin adini saklayan metinsel degisken.
    private int katSayisi; // Binanin toplam kat sayisini tutan tam sayi degisken.
    private double enerjiTuketimi; // Binanin anlik enerji tuketim miktarini tutan ondalikli degisken.
    private int binaYasi; // Binanin kac yillik bir yapi oldugunu saklayan tam sayi degisken.

    // Parametreli Constructor (Yapici Metot): Yeni bir bina alt sinifi olusturulurken calisir.
    // Disaridan gelen ilk degerleri nesnenin private degiskenlerine atamakla gorevlidir.
    public Bina(String binaAdi, int katSayisi, double enerjiTuketimi, int binaYasi) {
        // 'this.binaAdi = binaAdi' satiri, disaridan gelen parametreyi sinifin kendi private degiskenine atar.
        this.binaAdi = binaAdi;
        // 'this.katSayisi = katSayisi' satiri, parametre olarak gelen kat sayisini sinif icindeki alana esitler.
        this.katSayisi = katSayisi;
        // 'this.enerjiTuketimi = enerjiTuketimi' satiri, baslangic enerji tuketim degerini atar.
        this.enerjiTuketimi = enerjiTuketimi;
        // 'this.binaYasi = binaYasi' satiri, gelen yas bilgisini nesnenin binaYasi alanina kaydeder.
        this.binaYasi = binaYasi;
    } // Constructor metodunun bitis parantezi.

    // 'enerjiHarca' metodunun birinci hali: Parametre almaz, binanin standart enerji harcamasini temsil eder.
    public void enerjiHarca() {
        // Bu blok icerisinde binanin varsayilan enerji harcama mantigi yurutulur.
    } // 'enerjiHarca' birinci halinin bitis parantezi.

    // METHOD OVERLOADING (Metot Asiri Yukleme) - Senaryo 2:
    // Ayni isimli metot, farkli bir parametre yapisi (double ekTuketim) alarak enerji harcamasini artirir.
    // Boylece sehirdeki yogun saatlerdeki ek enerji yuku simule edilir.
    public void enerjiHarca(double ekTuketim) {
        // 'this.enerjiTuketimi += ekTuketim' satiri, mevcut tuketime disaridan gelen ek yuku ilave eder.
        this.enerjiTuketimi += ekTuketim;
    } // 'enerjiHarca' ikinci halinin bitis parantezi.

    // 'bilgiGoster' metodu: Binanin adi, kat sayisi, gideri gibi verilerini ekranda listelemek icin kullanilir.
    public void bilgiGoster() {
        // Bu blok icinde arayuzdeki bilesenlere gonderilecek metinler hazirlanir.
    } // 'bilgiGoster' metodunun bitis parantezi.

    // ABSTRACT METOT: Govdesi (suslu parantezleri) olmayan soyut bir metottur.
    // Bu siniftan turetilen her alt sinif (Ev, Hastane vb.) bu metodu kendine has gider formulle dolduracaktir.
    public abstract double aylikGiderHesapla();

    // GETTER METODU: Dis siniflarin, private olan bina adini guvenli bir sekilde okumasini saglar.
    public String getBinaAdi() {
        // 'return binaAdi' satiri, cagrilan yere binanin adini geri dondurur.
        return binaAdi;
    } // 'getBinaAdi' metodunun bitis parantezi.

    // SETTER METODU: Dis siniflarin, private olan bina adini guvenli bir sekilde degistirmesini saglar.
    public void setBinaAdi(String binaAdi) {
        // 'this.binaAdi = binaAdi' satiri, yeni ismi sinif icindeki private alana kaydeder.
        this.binaAdi = binaAdi;
    } // 'setBinaAdi' metodunun bitis parantezi.

    // GETTER METODU: Binanin kac katli oldugunun disaridan ogrenilmesini saglar.
    public int getKatSayisi() {
        // Toplam kat sayisi degerini tam sayi olarak geri gonderir.
        return katSayisi;
    } // 'getKatSayisi' metodunun bitis parantezi.

    // SETTER METODU: Binanin kat sayisi bilgisinin program icinden degistirilmesini saglar.
    public void setKatSayisi(int katSayisi) {
        // Yeni kat sayisi degerini private alana yazar.
        this.katSayisi = katSayisi;
    } // 'setKatSayisi' metodunun bitis parantezi.

    // GETTER METODU: Binanin anlik enerji tuketim degerini okumak icin kullanilir.
    public double getEnerjiTuketimi() {
        // Ondalikli enerji tuketim miktarini dondurur.
        return enerjiTuketimi;
    } // 'getEnerjiTuketimi' metodunun bitis parantezi.

    // SETTER METODU: Binanin enerji tuketim miktarini guncellemeye yarar.
    public void setEnerjiTuketimi(double enerjiTuketimi) {
        // Yeni enerji tuketimini private alana kaydeder.
        this.enerjiTuketimi = enerjiTuketimi;
    } // 'setEnerjiTuketimi' metodunun bitis parantezi.

    // GETTER METODU: Binanin yas bilgisini okumaya yarar.
    public int getBinaYasi() {
        // Binanin yasini tam sayi olarak geri gonderir.
        return binaYasi;
    } // 'getBinaYasi' metodunun bitis parantezi.

    // SETTER METODU: Binanin yas bilgisini kontrollu bir sekilde gunceller.
    public void setBinaYasi(int binaYasi) {
        // Yeni yas degerini private alana kaydeder.
        this.binaYasi = binaYasi;
    } // 'setBinaYasi' metodunun bitis parantezi.

} // 'Bina' abstract sinifinin en dis bitis parantezi.