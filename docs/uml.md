classDiagram
    class Billable {
        <<interface>>
        +addCharge(double amount) boolean
        +payBill(double amount) boolean
    }
    class Person {
        <<static>> -idGenerator : int
        #id : int
        -name : String
        -age : int
        +getId() int
        +getName() String
        +getAge() int
        +setName(String) void
        +setAge(int) void
        ~hasValidName() boolean
        +displayInfo() void
        +toString() String
    }
    class Patient {
        -diagnosis : String
        -outstandingBalance : double
        +addCharge(double) boolean
        +payBill(double) boolean
        +displayInfo() void
        +toString() String
    }
    class Doctor {
        -specialization : String
        -salary : double
        +setSpecialization(String) void
        +setSalary(double) void
        +displayInfo() void
        +toString() String
    }
    class Department {
        -name : String
        -doctors : Doctor[]
        +displayInfo() void
    }
    class AppointmentDetails {
        -date : String
        -time : String
        -room : String
        +toString() String
    }
    class Appointment {
        -patient : Patient
        -doctor : Doctor
        -details : AppointmentDetails
        +displayInfo() void
    }
    Person <|-- Patient
    Person <|-- Doctor
    Billable <|.. Patient
    Department o-- "0..*" Doctor : aggregation
    Appointment --> Patient : association
    Appointment --> Doctor : association
    Appointment *-- "1" AppointmentDetails : composition
