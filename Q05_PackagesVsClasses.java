/**
 * Question 8: What is being done in this statement? Scanner input = new Scanner(System.in);
 * Answer: This creates a Scanner object to read input from keyboard
 */

import java.util.Scanner;

public class Q08_ScannerExplanation {
    public static void main(String[] args) {
        System.out.println("=== SCANNER STATEMENT EXPLANATION ===\n");
        
        System.out.println("Statement: Scanner input = new Scanner(System.in);\n");
        
        System.out.println("BREAKDOWN:");
        System.out.println("┌─────────┐ ┌─────┐ ┌───┐ ┌─────────┐ ┌──────────┐");
        System.out.println("│ Scanner │ │input│ │ = │ │   new   │ │Scanner(  │");
        System.out.println("│  Class  │ │ var │ │   │ │ keyword │ │System.in)│");
        System.out.println("└─────────┘ └─────┘ └───┘ └─────────┘ └──────────┘\n");
        
        System.out.println("1. Scanner - The class name (from java.util package)");
        System.out.println("2. input - The variable name (can be any valid name)");
        System.out.println("3. = - Assignment operator");
        System.out.println("4. new - Keyword to create a new object");
        System.out.println("5. Scanner(System.in) - Constructor call");
        System.out.println("   • Scanner() - Constructor of Scanner class");
        System.out.println("   • System.in - Standard input stream (keyboard)");
        
        System.out.println("\n=== PRACTICAL DEMONSTRATION ===\n");
        
        // Creating the Scanner object
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Now let's use it to read input:");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.println("\nYou entered:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        
        // Always close the scanner
        scanner.close();
        
        System.out.println("\n=== KEY POINTS ===");
        System.out.println("• Must import java.util.Scanner");
        System.out.println("• Scanner reads from System.in (keyboard)");
        System.out.println("• Has methods like nextLine(), nextInt(), nextDouble()");
        System.out.println("• Always close() the scanner when done");
    }
}