// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 3

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;
    private double baseSalary;

    public CommissionEmployee(String name, String staffId,
                              double baseSalary, double salesTotal,
                              double commissionRate) {

        super(name, staffId);
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public double calculatePay() {
        return baseSalary +
               (salesTotal * commissionRate);
    }

    @Override
    public double earnings() {
        return calculatePay();
    }

    public String getRole() {
        return "Commission";
    }
}