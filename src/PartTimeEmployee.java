package src;

public class PartTimeEmployee extends  Employee{
    private double times;
    private double workingHours;


    public PartTimeEmployee(String name,
                            double paymentPerHour) {
        super(name, paymentPerHour);
    }

    public PartTimeEmployee(String name, double paymentPerHour, double times, double workingHours) {
        super(name, paymentPerHour);
        this.times = times;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return paymentPerHour/times * workingHours ;
    }
}
