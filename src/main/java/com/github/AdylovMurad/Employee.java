package com.github.AdylovMurad;

public class Employee {
    private String fullName;
    private Integer age;
    private String department;
    private Double salary;

    public Employee(String fullName, Integer age, String department, Double salary) {
        setFullName(fullName);
        setAge(age);
        setDepartment(department);
        setSalary(salary);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        if (age != null && age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным!");
        }

        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        var fullName = getFullName();
        var age = getAge();
        var department = getDepartment();
        var salary = getSalary();

        return String.format("Full name: %-18s | Age: %d | Department: %-12s | Salary: %.2f",
                fullName, age, department, salary);
    }
}
