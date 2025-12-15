package com.shurpeta.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TariffModelsTest {

    @Test
    void testBasicTariffCreationAndCSV() {
        BasicTariff tariff = new BasicTariff("BasicTest", 100.0, 50, 10, 5);

        assertEquals("BasicTest", tariff.getName());
        assertEquals(100.0, tariff.getPrice());
        assertEquals(50, tariff.getClients());
        assertEquals(10, tariff.getMinutes());
        assertEquals(5, tariff.getInternetGb());

        String expected = "Basic,BasicTest,100.0,50,10,5";
        assertEquals(expected, tariff.toCSV());
    }

    @Test
    void testInternetTariffCSV() {
        InternetTariff tariff = new InternetTariff("NetTest", 200.0, 100, 20, 50);
        String expected = "Internet,NetTest,200.0,100,20,50";
        assertEquals(expected, tariff.toCSV());
    }

    @Test
    void testUnlimitedTariffCSV() {
        UnlimitedTariff tariff = new UnlimitedTariff("UnlimTest", 500.0, 10, 9999, 9999);
        String expected = "Unlimited,UnlimTest,500.0,10,9999,9999";
        assertEquals(expected, tariff.toCSV());
    }

    @Test
    void testToString() {
        BasicTariff tariff = new BasicTariff("Test", 100, 1, 1, 1);
        assertNotNull(tariff.toString());
        assertTrue(tariff.toString().contains("Test"));
    }
}