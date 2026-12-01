package org.example;

import org.example.enums.Plan;

public class Main {

    public static void main(String[] args) {
        start();
    }

    public static void start() {
        Healthplan healthplan = new Healthplan(1, "A Sigorta", Plan.BASIC);
        System.out.println(healthplan);

        String[] healthPlans = new String[2];
        healthPlans[0] = healthplan.getName();
        Employee employee = new Employee(1, "John Doe", "jd@test.com", "1234", healthPlans);
        employee.addHealthPlan(1, "B Sigorta");
        System.out.println(employee);

        String[] developerNames = new String[2];
        developerNames[0] = employee.getFullName();
        Company company = new Company(1, "Workintech", -500, developerNames);
        company.addEmployee(1, "Jane Doe");
        System.out.println(company);
    }
}