// Name: Dexter kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class CommissionEmployee {
    private final String name;
    private final int staffId;
    private final double baseSalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, int staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        this.name = name;
        this.staffId = staffId;
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public String getName() { return name; }
    public int getStaffId() { return staffId; }
    public double getBaseSalary() { return baseSalary; }
    public double getSalesTotal() { return salesTotal; }
    public double getCommissionRate() { return commissionRate; }

    public double calculatePay() {
        return baseSalary + (salesTotal * commissionRate);
    }

    public String getRole() { return "Commission"; }
}