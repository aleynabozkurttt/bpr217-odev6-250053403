package depo;

import model.*;
import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class CsvKitapDeposu implements KitapDeposu {
    public void kitaplariKaydet(List<Kitap> kitaplar) throws IOException {
        List<String> satirlar = new ArrayList<>();
        satirlar.add("kitapKodu;baslik;yazar;tur;sayfaSayisi;durum;puan");
        for (Kitap k : kitaplar)
            satirlar.add(k.kitapKodu+";"+k.baslik+";"+k.yazar+";"+k.tur+";"+k.sayfaSayisi+";"+k.durum+";"+k.puan);
        Files.createDirectories(Path.of("veri"));
        Files.write(Path.of("veri/kitaplar.csv"), satirlar);
    }

    public List<Kitap> kitaplariYukle() throws IOException {
        List<Kitap> liste = new ArrayList<>();
        Path p = Path.of("veri/kitaplar.csv");
        if (!Files.exists(p)) return liste;
        for (String s : Files.readAllLines(p).stream().skip(1).toList()) {
            try {
                String[] a = s.split(";");
                Kitap k = new Kitap(a[0], a[1], a[2], Tur.valueOf(a[3]), Integer.parseInt(a[4]));
                k.durum = OkumaDurumu.valueOf(a[5]);
                k.puan = Integer.parseInt(a[6]);
                liste.add(k);
            } catch (Exception e) {
                System.out.println("Hatalı satır");
            }
        }
        return liste;
    }

    public void oturumlariKaydet(List<OkumaOturumu> oturumlar) {
    }

    public List<OkumaOturumu> oturumlariYukle() {
        return new ArrayList<>();
    }
}
