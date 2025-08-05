//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Employee employee = new Employee();
            employee = employee.readEmployeeDetails();
            employee.showDetails();
            employee.printValidId(employee.getId());

        // Bonus examples
        System.out.println("\nBonus (base 5000): " + employee.calculateBonus(5000));
        System.out.println("Bonus (base 5000, rating 5): " + employee.calculateBonus(5000, 5));

        // String Analysis
        StringAnalyser.reverseString("Welcome to HDFC Life");
        System.out.println();
        StringAnalyser.demonstrateMutability();
        System.out.println();
        StringAnalyser.stringMethodsDemo();

        // Array task
        System.out.println();
        ArrayTasks.processScores();

        System.out.println("\nMultiplication Table:");
        ArrayTasks.printMultiplicationTable();

        // Command-line args sum
        ArrayTasks.sumFromArgs(args);


        }
    }
