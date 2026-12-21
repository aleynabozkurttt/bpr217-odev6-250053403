package servis;

import model.*;
import java.util.*;
import java.util.function.Predicate;

public class Kitaplik {
    public List<Kitap> kitaplar = new ArrayList<>();

    public void kitapEkle(Kitap k) {
        kitaplar.add(k);
    }

    public void kitapSil(String kod) {
        kitaplar.removeIf(k -> k.kitapKodu.equals(kod));
    }

    public List<Kitap> filtrele(Predicate<Kitap> kosul) {
        return kitaplar.stream().filter(kosul).toList();
    }

    public List<Kitap> sirala(Comparator<Kitap> c) {
        return kitaplar.stream().sorted(c).toList();
    }
}
