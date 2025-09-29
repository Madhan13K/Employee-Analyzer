package com.company.analyzer;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeAnalyzer {
    private final Map<String, Employee> employees;
    private final Map<String, List<Employee>> managerToSubs;

    public EmployeeAnalyzer(List<Employee> employeeList) {
        this.employees = employeeList.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e));

        this.managerToSubs = new HashMap<>();
        for (Employee e : employeeList) {
            if (e.getManagerId() != null) {
                managerToSubs.computeIfAbsent(e.getManagerId(), k -> new ArrayList<>()).add(e);
            }
        }
    }

    public void findUnderpaidManagers() {
        System.out.println("=== Underpaid Managers ===");
        for (var entry : managerToSubs.entrySet()) {
            Employee manager = employees.get(entry.getKey());
            if (manager == null) continue;

            List<Employee> subs = entry.getValue();
            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double minSalary = avg * 1.2;

            if (manager.getSalary() < minSalary) {
                System.out.printf("%s earns %.2f, should earn at least %.2f (diff %.2f)%n",
                        manager, manager.getSalary(), minSalary, (minSalary - manager.getSalary()));
            }
        }
    }

    public void findOverpaidManagers() {
        System.out.println("\n=== Overpaid Managers ===");
        for (var entry : managerToSubs.entrySet()) {
            Employee manager = employees.get(entry.getKey());
            if (manager == null) continue;

            List<Employee> subs = entry.getValue();
            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double maxSalary = avg * 1.5;

            if (manager.getSalary() > maxSalary) {
                System.out.printf("%s earns %.2f, should earn at most %.2f (diff %.2f)%n",
                        manager, manager.getSalary(), maxSalary, (manager.getSalary() - maxSalary));
            }
        }
    }

    public void findTooLongChains() {
        System.out.println("\n=== Employees with Too Long Reporting Chains ===");
        for (Employee e : employees.values()) {
            int depth = getDepth(e);
            if (depth > 4) {
                System.out.printf("%s has depth %d (exceeds by %d)%n", e, depth, (depth - 4));
            }
        }
    }

    private int getDepth(Employee e) {
        int depth = 0;
        Employee current = e;

        while (current != null && current.getManagerId() != null) {
            Employee manager = employees.get(current.getManagerId());
            if (manager == null) break; // missing manager, stop
            depth++;
            current = manager;
        }
        return depth;
    }
}
