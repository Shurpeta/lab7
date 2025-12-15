package com.shurpeta.command;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.shurpeta.models.*;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class TariffManagerTest {

    private TariffManager manager;
    private final String TEST_FILE = "tariffs.csv";

    @BeforeEach
    void setUp() {
        manager = new TariffManager();
        new File(TEST_FILE).delete();
    }

    @AfterEach
    void tearDown() {
        new File(TEST_FILE).delete();
    }

    @Test
    void testAddAndCountTariffs() {
        manager.countClients();
        manager.addTariff(new BasicTariff("T1", 100, 10, 50, 5));
        manager.addTariff(new InternetTariff("T2", 200, 20, 100, 10));
        manager.saveToFile();

        TariffManager newManager = new TariffManager();
        newManager.loadFromFile();
    }

    @Test
    void testDeleteTariff() {
        manager.addTariff(new BasicTariff("ToDelete", 100, 10, 50, 5));
        boolean deleted = manager.deleteTariff("ToDelete");
        assertTrue(deleted, "Тариф мав бути видалений");

        boolean notFound = manager.deleteTariff("NonExistent");
        assertFalse(notFound, "Тарифу не існує, має повернути false");
    }

    @Test
    void testSaveAndLoad() throws IOException {
        manager.addTariff(new BasicTariff("SaveTest", 150.0, 100, 60, 10));
        manager.saveToFile();

        assertTrue(new File(TEST_FILE).exists(), "Файл мав створитися");

        TariffManager loadedManager = new TariffManager();
        loadedManager.loadFromFile();
        boolean exists = loadedManager.deleteTariff("SaveTest");
        assertTrue(exists, "Завантажений менеджер має містити збережений тариф");
    }

    @Test
    void testLoadDefaultDataWhenFileMissing() {
        new File(TEST_FILE).delete();

        manager.loadFromFile();
        boolean foundDefault = manager.deleteTariff("Start");
        assertTrue(foundDefault, "Метод мав завантажити дефолтні дані, де є 'Економ'");
    }

    @Test
    void testSort() {
        manager.addTariff(new BasicTariff("Cheap", 50.0, 10, 10, 1));
        manager.addTariff(new BasicTariff("Expensive", 500.0, 10, 10, 1));
        manager.addTariff(new BasicTariff("Mid", 100.0, 10, 10, 1));
        manager.sort(true);
    }
}