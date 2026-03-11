import src.Employee;
import src.FullTimeEmployee;
import src.PartTimeEmployee;

public class App {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("John", 100, 10);
        Employee e2 = new PartTimeEmployee("Jane", 50, 2, 4);
        System.out.println(e1.calculateSalary());
    }
}
