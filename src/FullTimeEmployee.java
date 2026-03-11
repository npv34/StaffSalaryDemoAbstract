package src;

public class FullTimeEmployee extends Employee{
    private double times;

    public FullTimeEmployee(String name,
                            double paymentPerHour) {
        super(name, paymentPerHour);
    }

    public FullTimeEmployee(String name, double paymentPerHour, double times) {
        super(name, paymentPerHour);
        this.times = times;
    }

    @Override
    public double calculateSalary() {
        return paymentPerHour/times * 8 ;
    }
}
