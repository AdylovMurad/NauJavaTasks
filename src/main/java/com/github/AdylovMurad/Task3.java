package com.github.AdylovMurad;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class Task3 implements Runnable {
    private Random random = new Random();

    @Override
    public void run() {
        var employees = generateEmployees(5);
        System.out.println("Сотрудники:");
        employees.forEach(System.out::println);

        System.out.println("Сотрудники по возрастанию зарплаты:");
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(System.out::println);
    }

    private ArrayList<Employee> generateEmployees(int count) {
        var firstNames = new String[] { "Mark", "Alex", "Ivan", "Tirion", "Michael" };
        var lastNames = new String[] { "Markov", "Klimt", "Ivanov", "Romanov", "Jackson" };
        var departments = new String[] { "Developer", "HR", "Lawyer", "Support", "Doctor" };

        var employees = new ArrayList<Employee>();

        for (var i = 0; i < count; i++) {
            var fullName = getRandomElement(firstNames) + " " + getRandomElement(lastNames);
            var age = random.nextInt(18, 81);
            var department = getRandomElement(departments);
            var salary = random.nextDouble() * 1000;

            employees.add(new Employee(fullName, age, department, salary));
        }

        return employees;
    }

    private String getRandomElement(String[] array) {
        var randomIndex = random.nextInt(array.length);
        return array[randomIndex];
    }
}