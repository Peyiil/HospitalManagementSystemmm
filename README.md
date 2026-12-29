# HospitalManagementSystem

Java OOP project demonstrating inheritance, encapsulation, interfaces (`Billable`), relationships (association, aggregation, composition), polymorphism, and a console menu.

## Run Instructions
1. Open the project in IntelliJ IDEA.
2. Run `Main.java`.

## Test Scenarios
| Scenario | Expected Result |
|---|---|
| Create Patient & Doctor objects | Unique IDs across subclasses |
| Invalid name, age, or salary | Safe defaults / unchanged value |
| Charge 2000 to balance 5000 | Balance becomes 7000 |
| Pay 3000 from balance 7000 | Balance becomes 4000 |
| Pay 5000 from balance 4000 | Rejected; balance unchanged |
| Zero / negative / nonfinite amount | Rejected; balance unchanged |
| Update doctor specialization | Appointment reflects updated value |
| Unknown ID or invalid input | Error message; menu continues |
| Exit | Terminates normally |
