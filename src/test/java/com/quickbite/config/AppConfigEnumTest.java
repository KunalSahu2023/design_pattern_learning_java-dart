package com.quickbite.config;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AppConfigEnumTest {

    @Test
    void sameInstanceEverywhere() {
        assertSame(AppConfigEnum.INSTANCE, AppConfigEnum.valueOf("INSTANCE"));
    }

    @Test
    void hasDefaultGst() {
        assertEquals(new BigDecimal("0.05"), AppConfigEnum.INSTANCE.getGstrate());
    }

    @Test
    void reflectionCannotCreateSecondInstance() {
        Constructor<?> ctor = AppConfigEnum.class.getDeclaredConstructors()[0];
        ctor.setAccessible(true);
        assertThrows(IllegalArgumentException.class, () -> ctor.newInstance("COPY", 1));
    }

    @Test
    void reflectionBreaksHolderVersion() throws Exception {
        Constructor<AppConfig> ctor = AppConfig.class.getDeclaredConstructor();
        ctor.setAccessible(true);
        assertNotSame(AppConfig.getInstance(), ctor.newInstance());
    }
}