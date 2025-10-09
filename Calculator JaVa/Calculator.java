import java.util.Scanner;

class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
    int subtract(int a, int b) { return a - b; }
    double multiply(double a, double b) { return a * b; }
    double divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return (double) a / b;
    }
}

class UserInterface {
    Scanner scanner = new Scanner(System.in);
    
    void performAddition(Calculator calc) {
        System.out.print("Enter two integers: ");
        System.out.println("Result: " + calc.add(scanner.nextInt(), scanner.nextInt()));
    }
    
    void performSubtraction(Calculator calc) {
        System.out.print("Enter two integers: ");
        System.out.println("Result: " + calc.subtract(scanner.nextInt(), scanner.nextInt()));
    }
    
    void performMultiplication(Calculator calc) {
        System.out.print("Enter two doubles: ");
        System.out.println("Result: " + calc.multiply(scanner.nextDouble(), scanner.nextDouble()));
    }
    
    void performDivision(Calculator calc) {
        System.out.print("Enter two integers: ");
        try {
            System.out.println("Result: " + calc.divide(scanner.nextInt(), scanner.nextInt()));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
    
    void mainMenu(Calculator calc) {
        while (true) {
            System.out.println("Welcome to the Calculator Application!");
            System.out.println("1. Add Numbers\n2. Subtract Numbers\n3. Multiply Numbers\n4. Divide Numbers\n5. Exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: performAddition(calc); break;
                case 2: performSubtraction(calc); break;
                case 3: performMultiplication(calc); break;
                case 4: performDivision(calc); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        new UserInterface().mainMenu(calc);
    }
}
