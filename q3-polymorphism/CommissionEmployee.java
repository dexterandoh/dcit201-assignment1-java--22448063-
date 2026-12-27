// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (!Double.isFinite(salesTotal) || salesTotal < 0) {
            throw new IllegalArgumentException("Sales total must be finite and non-negative.");
        }
        if (!Double.isFinite(commissionRate) || commissionRate < 0) {
            throw new IllegalArgumentException("Commission rate must be finite and non-negative.");
        }

        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getBaseSalary() {
        return getMonthlySalary();
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return getMonthlySalary() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }

    @Override
    public String getDescription() {
        return "earns a base salary plus commission.";
    }
}
