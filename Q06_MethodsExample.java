/**
 * Question 5: How packages differ from a class?
 * Answer: Packages are containers for classes, while classes are blueprints for objects
 */

// Package declaration (this file belongs to this package)
package mypackage;

// Import statement - using a package
import java.util.Scanner;  // Scanner is a class in the java.util package
import java.util.*;        // Imports all classes from java.util package

public class Q05_PackagesVsClasses {
    public static void main(String[] args) {
        System.out.println("=== PACKAGES VS CLASSES ===\n");
        
        System.out.println("PACKAGE:");
        System.out.println("• A package is a container that groups related classes");
        System.out.println("• Provides namespace management (prevents naming conflicts)");
        System.out.println("• Controls access protection");
        System.out.println("• Physically: a directory/folder");
        System.out.println("• Example: java.util, java.io, mypackage");
        
        System.out.println("\nCLASS:");
        System.out.println("• A class is a blueprint for creating objects");
        System.out.println("• Defines attributes (variables) and behaviors (methods)");
        System.out.println("• Physically: a .java file");
        System.out.println("• Example: Scanner, String, Q05_PackagesVsClasses");
        
        System.out.println("\n=== RELATIONSHIP ===");
        System.out.println("• Packages CONTAIN classes");
        System.out.println("• This class (Q05_PackagesVsClasses) is in the package: " 
                           + Q05_PackagesVsClasses.class.getPackage());
        
        // Using a class from a package
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n• Scanner class comes from java.util package");
        scanner.close();
    }
}