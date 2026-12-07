class Employee {
    public String name;
    public int id;
    public String department;

    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0.0;
    }
}

class FullTimeEmployee extends Employee {
    public double fixedSalary;

    public FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {
    public double hourlyRate;
    public int hoursWorked;

    public PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    public String projectName;
    public double contractAmount;

    public ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return contractAmount;
    }
}

public class problem_8_a {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Ahosun", 101, "IT", 50000);
        Employee e2 = new PartTimeEmployee("Rafi", 102, "Support", 500, 40);
        Employee e3 = new ContractEmployee("Nadia", 103, "Design", "App UI", 35000);

        System.out.println(e1.name + " Pay: " + e1.calculatePay());
        System.out.println(e2.name + " Pay: " + e2.calculatePay());
        System.out.println(e3.name + " Pay: " + e3.calculatePay());
    }
}