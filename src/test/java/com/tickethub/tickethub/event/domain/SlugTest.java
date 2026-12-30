package com.tickethub.tickethub.event.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SlugTest {

    @Test
    void boDauTiengViet() {
        assertEquals("dem-nhac-mua-dong-2027", Slug.from("Đêm nhạc Mùa Đông 2027"));
    }

    @Test
    void boKyTuDacBietVaKhoangTrang() {
        assertEquals("rock-roll-live", Slug.from("  Rock & Roll!!! Live  "));
    }
}