package com.tickethub.tickethub.event.domain;

import java.text.Normalizer;
import java.util.Locale;

public final class Slug {

    private Slug() {
    }

    // "Đêm nhạc Mùa Đông 2027" -> "dem-nhac-mua-dong-2027"
    public static String from(String text) {
        String s = text.trim().toLowerCase(Locale.ROOT).replace('đ', 'd');
        s = Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        s = s.replaceAll("[^a-z0-9]+", "-");
        s = s.replaceAll("^-+|-+$", "");
        return s;
    }
}