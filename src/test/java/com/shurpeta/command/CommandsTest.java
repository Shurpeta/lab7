package com.shurpeta.command;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommandsTest {

    private TariffManager manager;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        manager = new TariffManager();
        System.setOut(new PrintStream(outContent));
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @Test
    void testAddCommand() {

        String input = "1\nTestTariff\n100\n50\n200\n10\n";
        provideInput(input);

        AddCommand cmd = new AddCommand(manager);
        cmd.execute(null);

        assertTrue(manager.deleteTariff("TestTariff"));
    }

    @Test
    void testFindCommandManualInput() {
        String input = "0 100 0 100\n";
        provideInput(input);

        FindCommand cmd = new FindCommand(manager);
        cmd.execute(null);
        assertTrue(outContent.toString().contains("Введіть 4 числа"));
    }

    @Test
    void testFindCommandWithArguments() {
        FindCommand cmd = new FindCommand(manager);
        assertDoesNotThrow(() -> cmd.execute("0 100 0 10"));
    }

    @Test
    void testDeleteCommandInteractive() {
        String name = "InteractiveDelete";
        provideInput(name + "\n");
        DeleteCommand cmd = new DeleteCommand(manager);
        assertDoesNotThrow(() -> cmd.execute(null));
    }

    @Test
    void testDeleteCommandDirectArgument() {
        DeleteCommand cmd = new DeleteCommand(manager);
        cmd.execute("SomeName");
        assertTrue(outContent.toString().contains("не знайдено") || outContent.toString().contains("видалено"));
    }

    @Test
    void testSortCommand() {
        SortCommand cmd = new SortCommand(manager);
        cmd.execute("asc");
        assertTrue(outContent.toString().contains("Відсортовано"));

        cmd.execute("desc");
        assertTrue(outContent.toString().contains("Відсортовано"));
    }
}