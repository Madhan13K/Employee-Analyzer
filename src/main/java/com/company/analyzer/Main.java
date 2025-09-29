package com.company.analyzer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(Main.class.getResourceAsStream("/employees.csv"))))) {
            String line;
            boolean header = true;
            while ((line = br.readLine()) != null) {
                if (header) { header = false; continue; } // skip header
                String[] parts = line.split(",");
                if (parts.length < 5) continue;

                employees.add(new Employee(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        Double.parseDouble(parts[3].trim()),
                        parts[4].trim()
                ));
            }
        }

        EmployeeAnalyzer analyzer = new EmployeeAnalyzer(employees);
        analyzer.findUnderpaidManagers();
        analyzer.findOverpaidManagers();
        analyzer.findTooLongChains();
    }
}
