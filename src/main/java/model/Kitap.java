package model;

public class Kitap {
    public String kitapKodu, baslik, yazar;
    public Tur tur;
    public int sayfaSayisi, puan;
    public OkumaDurumu durum = OkumaDurumu.OKUNACAK;

    public Kitap(String kod, String baslik, String yazar, Tur tur, int sayfa) {
        this.kitapKodu = kod;
        this.baslik = baslik;
        this.yazar = yazar;
        this.tur = tur;
        this.sayfaSayisi = sayfa;
    }

    public String toString() {
        return baslik + " - " + yazar;
    }
}
