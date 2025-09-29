package com.company.analyzer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeAnalyzerTest {
    private EmployeeAnalyzer analyzer;

    @BeforeEach
    void setUp() {
        List<Employee> employees = List.of(
                new Employee("123", "Joe", "Doe", 60000, null),   // Manager of 124 & 125
                new Employee("124", "Martin", "Chekov", 45000, "123"),
                new Employee("125", "Bob", "Ronstad", 47000, "123"),
                new Employee("300", "Alice", "Hasacat", 50000, "124"),
                new Employee("305", "Brett", "Hardleaf", 34000, "300")
        );
        analyzer = new EmployeeAnalyzer(employees);
    }

    @Test
    void testUnderpaidManagers() {
        assertTrue(getConsoleOutput(analyzer::findUnderpaidManagers).contains("Martin"));
    }

    @Test
    void testOverpaidManagers() {
        assertFalse(getConsoleOutput(analyzer::findOverpaidManagers).contains("Joe"));
        assertFalse(getConsoleOutput(analyzer::findOverpaidManagers).contains("Martin"));
        assertFalse(getConsoleOutput(analyzer::findOverpaidManagers).contains("Alice"));
    }

    @Test
    void testTooLongChains() {
        assertFalse(getConsoleOutput(analyzer::findTooLongChains).contains("Brett"));
    }

    private String getConsoleOutput(Runnable method) {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream oldOut = System.out;
        System.setOut(ps);

        method.run();

        System.out.flush();
        System.setOut(oldOut);
        return baos.toString();
    }
}
