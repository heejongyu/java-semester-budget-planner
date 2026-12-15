# Java Semester & Budget Planner

A console-based Java application designed to help college students evaluate their semester course load, projected tuition costs, and weekly work-study balance.

## Key Features
* **Enrollment & Credit Tracking:** Calculates total semester credits across courses and determines Full-Time (12+ credits) or Part-Time status.
* **Tuition & Budget Check:** Estimates total tuition at $350.00 per credit and alerts the user if projected costs exceed their available semester budget.
* **Workload & Burnout Evaluation:** Combines estimated weekly study hours with weekly work hours to flag manageable (<50 hrs), moderate (50–80 hrs), or high-risk (>80 hrs) schedules.

## Technical Implementation
* **Object-Oriented Design:** Uses class inheritance (`Student` extending a `Person` base class) with encapsulated fields and getter methods.
* **Data Structures & Iteration:** Stores course names, credit hours, and study estimates in parallel arrays processed through standard and enhanced `for` loops.
* **Modular Methods:** Separates credit summation, tuition calculation, enrollment status, and schedule evaluation into dedicated helper methods.
* **Java Standard Library:** Uses `java.util.Scanner` for interactive console input and `java.time.LocalDate` to timestamp each generated plan.

## How to Run
```bash
javac SchoolPlanner.java
java SchoolPlanner
