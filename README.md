# Hospital Management System

A Java console application modeling patients, doctors, departments and appointments. It demonstrates encapsulation and validation, inheritance, overriding, the Billable interface, association, aggregation and composition.

## Run

Use JDK 11 or later. In IntelliJ IDEA, open the project, select a JDK and run `Main`. The sample data is recreated on each run; changes are in memory only.

From the project root:

```sh
javac -d out src/*.java
java -cp out Main
java -cp out TestScenarios
```

The menu displays patients (1), doctors (2), departments (3), appointments (4), finds a person by ID (5), adds a charge (6), pays a bill (7), updates a doctor's specialization (8), and exits (0).

## Design

`Person` supplies shared IDs, name and age. `Patient` and `Doctor` extend it and override display behavior. `Patient` implements `Billable`. A `Department` holds references to independent doctors (aggregation). An `Appointment` associates a patient and doctor, and creates its own `AppointmentDetails` (composition). The appointment reads the shared doctor's current specialization.

## Test evidence

`TestScenarios` was run in IntelliJ using the configured JDK; every check passed and the process exited with code 0. The table records input, expected result and observed result.

| Input / scenario | Expected | Actual |
|---|---|---|
| Patient and doctor objects | Distinct IDs across subclasses | Distinct IDs; PASS |
| Blank name, invalid age or salary | Safe defaults or unchanged values | Defaults / unchanged; PASS |
| Add 2000 to 5000 | 7000 | 7000; PASS |
| Pay 3000 from 7000 | 4000 | 4000; PASS |
| Pay 5000 from 4000 | Reject; balance 4000 | Rejected, 4000; PASS |
| Zero, negative, NaN and infinity amounts | Reject; balance unchanged | Rejected, 4000; PASS |
| Change doctor to Family medicine | Appointment shows updated specialization | Updated value shown; PASS |
| Department / appointment display | Linked doctor and patient, owned date, time and room | Correct linked objects and room; PASS |
| Menu 5, ID 99 | Error, menu continues | Person not found or invalid ID; menu continued |
| Menu input abc | Error, menu continues | Invalid choice; menu continued |
| Menu 0 | Normal termination | Goodbye; exit code 0 |

```
