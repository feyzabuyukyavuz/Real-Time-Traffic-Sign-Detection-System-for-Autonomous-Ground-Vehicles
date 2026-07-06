package model; // Bu arayuzun 'model' paketi altında yer aldıgını belirtir.

// Kamu guvenligi ve saglık araclarının (Polis, Ambulans) acil durumlara mudahale yetenegidir.
public interface AcilDurumMudahaleci {
    
    // Sehirden gelen ihbarlara (yangın, kaza vb.) mudahaleyi baslatan fonksiyon.
    void mudahaleEt(String olayAdi, String olayKonumu);
    
    // Mudahaleye giderken trafikte ustunluk saglamak adına sirenin acılması.
    void sirenAc();
    
} // 'AcilDurumMudahaleci' arayuzunun bitis parantezi.