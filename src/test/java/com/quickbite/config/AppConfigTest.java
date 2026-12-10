package com.quickbite.config;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class AppConfigTest {

    @Test
    void returnSameInstance(){
        assertSame(AppConfig.getInstance(), AppConfig.getInstance());
    }

    @Test
    void hasDefaultGST(){
        assertEquals(new BigDecimal("0.05"), AppConfig.getInstance().getGstRate());
    }
}
