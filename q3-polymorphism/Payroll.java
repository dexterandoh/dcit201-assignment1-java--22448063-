// Name: Dexter kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class Payroll {
    private Payroll() { }

    public static double totalPayroll(Object[] staff) {
        double total = 0;
        for (Object e : staff) {
            total += calculatePay(e);
        }
        return total;
    }

    private static double calculatePay(Object e) {
        try {
            return ((Number) e.getClass().getMethod("calculatePay").invoke(e)).doubleValue();
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("Employee does not provide a public calculatePay() method", ex);
        }
    }

    public static double calculateBonus(Object e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Object e, double percent) {
        return calculatePay(e) * percent / 100.0;
    }

    public static String describe(Object e) {
        if (hasPublicMethod(e, "getHoursWorked")) {
            return getName(e) + " is paid hourly for " + getHoursWorked(e) + " hours.";
        } else if (hasPublicMethod(e, "getSalesTotal")) {
            return getName(e) + " earns commission on sales of $"
                + String.format("%.2f", getSalesTotal(e)) + ".";
        } else {
            return getName(e) + " receives a fixed amount of $"
                    + String.format("%.2f", calculatePay(e)) + ".";
        }
    }

    private static String getName(Object e) {
        try {
            return String.valueOf(e.getClass().getMethod("getName").invoke(e));
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("Unable to retrieve employee name", ex);
        }
    }

    private static boolean hasPublicMethod(Object e, String name) {
        try {
            e.getClass().getMethod(name);
            return true;
        } catch (NoSuchMethodException ex) {
            return false;
        }
    }

    private static Object getHoursWorked(Object e) {
        try {
            return e.getClass().getMethod("getHoursWorked").invoke(e);
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("Unable to retrieve hours worked", ex);
        }
    }

    private static double getSalesTotal(Object e) {
        try {
            return ((Number) e.getClass().getMethod("getSalesTotal").invoke(e)).doubleValue();
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("Unable to retrieve sales total", ex);
        }
    }
}