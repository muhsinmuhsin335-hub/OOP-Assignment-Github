package org.example.OOPAssignment;

public class EPayrollandMSystem {

    static class Employee {
        private String id;
        private String name;
        private double baseSalary;

        public Employee(String id, String name, double baseSalary) {
            this.id = id;
            this.name = name;
            if (baseSalary < 0) {
                this.baseSalary = 0.0;
            } else {
                this.baseSalary = baseSalary;
            }
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getBaseSalary() {
            return baseSalary;
        }

        public double calculateTotalSalary() {
            return baseSalary;
        }

        public String getEmployeeDetails() {
            return "Employee [ID: " + id + ", Name: " + name
                    + ", Total Salary: " + calculateTotalSalary() + "]";
        }
    }

    static class Manager extends Employee {
        private double bonus;

        public Manager(String id, String name, double baseSalary, double bonus) {
            super(id, name, baseSalary);
            if (bonus < 0) {
                this.bonus = 0.0;
            } else {
                this.bonus = bonus;
            }
        }

        public double getBonus() {
            return bonus;
        }

        public void setBonus(double bonus) {
            if (bonus >= 0) {
                this.bonus = bonus;
            }
        }

        @Override
        public double calculateTotalSalary() {
            return getBaseSalary() + bonus;
        }

        @Override
        public String getEmployeeDetails() {
            return "Manager [ID: " + getId() + ", Name: " + getName()
                    + ", Total Salary: " + calculateTotalSalary()
                    + ", Bonus: " + bonus + "]";
        }
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee("E01", "Alice", 5000.0);
        System.out.println(emp1.calculateTotalSalary());
        System.out.println(emp1.getEmployeeDetails());

        Employee emp2 = new Employee("E02", "Airi", 7500.0);
        System.out.println(emp2.calculateTotalSalary());
        System.out.println(emp2.getEmployeeDetails());

        Manager mgr = new Manager("M01", "Dominique", 8000.0, 2000.0);
        System.out.println(mgr.calculateTotalSalary()); // 10000.0
        System.out.println(mgr.getEmployeeDetails());

        mgr.setBonus(-500.0);
        System.out.println(mgr.getBonus()); // 2000.0
    }
}