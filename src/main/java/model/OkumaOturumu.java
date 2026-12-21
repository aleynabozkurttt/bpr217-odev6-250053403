package model;

import java.time.LocalDate;

public record OkumaOturumu(String kitapKodu, LocalDate tarih, int okunanSayfa) {
}
