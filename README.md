# Employee Analyzer

# Employee Analyzer

This project analyzes a company's organizational structure based on employee salary data.  
It reads a CSV file of employees and produces three reports:

- **Underpaid managers** — managers who earn less than 20% above the average salary of their direct subordinates.  
- **Overpaid managers** — managers who earn more than 50% above the average salary of their direct subordinates.  
- **Employees with long reporting chains** — employees who have more than 4 managers between them and the CEO.

---

## 📄 Example Payload (`employees.csv`)

```csv
id,firstName,lastName,salary,managerId
123,Joe,Doe,60000,
124,Martin,Chekov,45000,123
125,Bob,Ronstad,47000,123
300,Alice,Hasacat,50000,124
305,Brett,Hardleaf,34000,300
```
----

# Sample Output

Which managers earn less than they should, and by how much?

Martin Chekov (ID 124) earns 45,000, but should earn at least 60,000 (underpaid by 15,000).
=== Underpaid Managers ===
124 - Martin Chekov earns 45000.00, should earn at least 60000.00 (diff 15000.00)

---

Which managers earn more than they should, and by how much?

None — all other managers are within allowed salary ranges.

---

Overpaid Managers

Which employees have a reporting line that is too long, and by how much?

None — the maximum depth in the sample is 3 (Brett → Alice → Martin → Joe), which is within the limit of 4.

---

Employees with Too Long Reporting Chains


----

# Rules Included

Manager Salary Constraint

Salary ≥ 120% of average subordinate salaries

Salary ≤ 150% of average subordinate salaries

Reporting Chain Constraint

No employee may have more than 4 managers above them (i.e., depth > 4)

Input file is a CSV with header row.

CEO has no manager (empty managerId).

Each employee has at most one manager.

Invalid or missing manager references are ignored safely.
