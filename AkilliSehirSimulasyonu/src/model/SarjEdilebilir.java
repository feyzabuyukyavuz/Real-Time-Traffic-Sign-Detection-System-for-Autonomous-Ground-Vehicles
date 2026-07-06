package model; // Bu arayüzün 'model' paketi altında yer aldığını belirtir.

// Elektrikli ulaşım araçlarının uyması gereken şarj ve batarya metotlarını tanımlayan interface.
public interface SarjEdilebilir {
    
    // Alt sınıfta içi doldurulacak olan şarj etme yeteneği.
    void sarjEt();
    
    // Batarya seviyesini ekranda veya log panelinde gösterecek olan metot.
    void pilDurumuGoster();
    
} // 'SarjEdilebilir' arayüzünün bitiş parantezi.