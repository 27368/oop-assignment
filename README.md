# Assignment One - Object-Oriented Programming Systems

**Student Name: Umutoniwase Benefice**  
**Student ID: 27368**

This project contains 6 complete systems demonstrating inheritance, encapsulation, validation, and Scanner-based input handling.

## Project Structure

```
src/
└── _27368/
    ├── q1/  # Stock Management System
    ├── q2/  # Flight Booking System
    ├── q3/  # Tax Administration System
    ├── q4/  # Procurement Management System
    ├── q5/  # Attendance Management System
    └── q6/  # Payroll Management System (RSSB)
```

## Package Naming Convention

- **Base Package**: `_27368` (student ID)
- **Sub-packages**: `q1`, `q2`, `q3`, `q4`, `q5`, `q6` (question numbers)
- **Full Package Names**: `_27368.q1`, `_27368.q2`, etc.

## How to Compile and Run

### Compilation

Navigate to the project root directory and compile all Java files:

```bash
cd /Users/moisesmac/Desktop/bene
javac -d bin src/_27368/q*/*.java
```

### Running Each System

#### Question 1 - Stock Management System
```bash
java -cp bin _27368.q1.StockManagementMain
```

#### Question 2 - Flight Booking System
```bash
java -cp bin _27368.q2.FlightBookingMain
```

#### Question 3 - Tax Administration System
```bash
java -cp bin _27368.q3.TaxAdminMain
```

#### Question 4 - Procurement Management System
```bash
java -cp bin _27368.q4.ProcurementMain
```

#### Question 5 - Attendance Management System
```bash
java -cp bin _27368.q5.AttendanceMain
```

#### Question 6 - Payroll Management System (RSSB)
```bash
java -cp bin _27368.q6.PayrollMain
```

## Features Implemented

### All Systems Include:
- ✅ 10-class inheritance hierarchy
- ✅ Encapsulation with private fields and getter/setter methods
- ✅ Constructor-based initialization with comprehensive validations
- ✅ Scanner class for user input
- ✅ Final class with required method (generateReport, calculateFare, computeTax, calculateTotal, generateSummary, generatePayslip)
- ✅ Complete data display of all inserted information
- ✅ **All outputs concatenated with student ID (27368) before printing**

### Validation Rules Implemented:
- All ID validations (must be > 0)
- Date validations (not null)
- Email format validations
- Phone number validations (10 digits)
- TIN validations (9 digits)
- RSSB number validations (8 digits)
- Numeric range validations (prices > 0, quantities ≥ 0, etc.)
- String format validations (codes, statuses, etc.)

## Output Format

All program outputs are prefixed with the student ID **27368** as required. For example:
```
27368==========================================
27368   STOCK MANAGEMENT SYSTEM
27368   Student ID: 27368
27368==========================================
```

## Notes

- All systems prompt for input in a logical order following the inheritance hierarchy
- Input validation occurs at construction time with clear error messages
- All inserted data is displayed after successful input with student ID prefix
- Final class methods are called and results are displayed with student ID prefix

## Example Input Format

When running any system, follow the prompts and provide data in the requested format:
- Dates: YYYY-MM-DD (e.g., 2024-01-15)
- Phone numbers: Exactly 10 digits (e.g., 1234567890)
- TIN numbers: Exactly 9 digits (e.g., 123456789)
- RSSB numbers: Exactly 8 digits (e.g., 12345678)
- Email: Valid email format (e.g., user@example.com)
- Boolean values: true or false
