public class EmployeeSalary {
    private final String employeeName;
    private final double basicSalary;
    private final double hraRate;
    private final double allowanceRate;
    private final double deductionRate;

    public EmployeeSalary(String employeeName, double basicSalary,
                          double hraRate, double allowanceRate, double deductionRate) {
        if (employeeName == null || employeeName.isBlank()) throw new IllegalArgumentException("Employee name is required");
        if (basicSalary < 0 || hraRate < 0 || allowanceRate < 0 || deductionRate < 0) {
            throw new IllegalArgumentException("Salary and rates cannot be negative");
        }
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.hraRate = hraRate;
        this.allowanceRate = allowanceRate;
        this.deductionRate = deductionRate;
    }

    public double grossSalary() {
        return basicSalary * (1 + hraRate + allowanceRate);
    }

    public double netSalary() {
        return grossSalary() - basicSalary * deductionRate;
    }

    public void printPayslip() {
        System.out.println("Employee: " + employeeName);
        System.out.printf("Basic salary: %.2f%nGross salary: %.2f%nNet salary: %.2f%n",
                basicSalary, grossSalary(), netSalary());
    }

    public static void main(String[] args) {
        EmployeeSalary employee = new EmployeeSalary("Karan Verma", 30000, 0.20, 0.10, 0.05);
        employee.printPayslip();
    }
}
