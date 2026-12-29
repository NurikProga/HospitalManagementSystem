```mermaid
classDiagram
    Person <|-- Patient
    Person <|-- Doctor
    Billable <|.. Patient
    Department "0..*" o-- "0..*" Doctor : aggregates
    Appointment "0..*" --> "1" Patient : patient
    Appointment "0..*" --> "1" Doctor : doctor
    Appointment "1" *-- "1" AppointmentDetails : owns
    class Billable
    <<interface>> Billable
    Billable : +addCharge(double) boolean
    Billable : +payBill(double) boolean
    Person : #int id
    Person : -String name
    Person : -int age
    Person : -int idGenerator$
    Person : +Person()
    Person : +Person(String, int)
    Person : -validName(String) boolean$
    Person : -validAge(int) boolean$
    Person : +getId() int
    Person : +getName() String
    Person : +getAge() int
    Person : +setName(String) boolean
    Person : +setAge(int) boolean
    Person : ~identityLabel() String
    Person : +displayInfo() void
    Person : +toString() String
    Patient : -String diagnosis
    Patient : -double outstandingBalance
    Patient : +Patient()
    Patient : +Patient(String, int, String, double)
    Patient : -validDiagnosis(String) boolean$
    Patient : -validNonNegative(double) boolean$
    Patient : -validPositive(double) boolean$
    Patient : +getDiagnosis() String
    Patient : +getOutstandingBalance() double
    Patient : +setDiagnosis(String) boolean
    Patient : +addCharge(double) boolean
    Patient : +payBill(double) boolean
    Patient : +idSummary() String
    Patient : +displayInfo() void
    Patient : +toString() String
    Doctor : -String specialization
    Doctor : -double salary
    Doctor : +Doctor()
    Doctor : +Doctor(String, int, String, double)
    Doctor : -validSpecialization(String) boolean$
    Doctor : -validSalary(double) boolean$
    Doctor : +getSpecialization() String
    Doctor : +getSalary() double
    Doctor : +setSpecialization(String) boolean
    Doctor : +setSalary(double) boolean
    Doctor : +displayInfo() void
    Doctor : +toString() String
    Department : -String name
    Department : -Doctor[] doctors
    Department : +Department(String, Doctor[])
    Department : +getName() String
    Department : +getDoctors() Doctor[]
    Department : +displayInfo() void
    Department : +toString() String
    Appointment : -Patient patient
    Appointment : -Doctor doctor
    Appointment : -AppointmentDetails details
    Appointment : +Appointment(Patient, Doctor, String, String, String)
    Appointment : +getPatient() Patient
    Appointment : +getDoctor() Doctor
    Appointment : +getDate() String
    Appointment : +getTime() String
    Appointment : +getRoom() String
    Appointment : +displayInfo() void
    Appointment : +toString() String
    AppointmentDetails : -String date
    AppointmentDetails : -String time
    AppointmentDetails : -String room
    AppointmentDetails : +AppointmentDetails(String, String, String)
    AppointmentDetails : -requireNonBlank(String) String$
    AppointmentDetails : +getDate() String
    AppointmentDetails : +getTime() String
    AppointmentDetails : +getRoom() String
    AppointmentDetails : +toString() String
    
```