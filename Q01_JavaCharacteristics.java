/**
 * Question 10: With examples, define a variable and explain different kinds of variables
 * Answer: Variable is a container for data. Java has 3 types of variables
 */

public class Q10_Variables {
    
    // ===== 1. INSTANCE VARIABLES (Object level) =====
    // Declared inside class but outside methods
    // Each object has its own copy
    String name;           // instance variable
    int age;               // instance variable
    double salary;         // instance variable
    
    // ===== 2. STATIC VARIABLES (Class level) =====
    // Declared with static keyword
    // Shared by all objects of the class
    static String companyName = "Java Corp";
    static int employeeCount = 0;
    static final String CEO = "James Gosling";  // constant
    
    // Constructor to initialize instance variables
    public Q10_Variables(String name, int age, double salary) {
        // 'this' refers to current object's instance variables
        this.name = name;
        this.age = age;
        this.salary = salary;
        employeeCount++;  // increment static variable
    }
    
    // Method demonstrating local variables
    public void displayInfo() {
        // ===== 3. LOCAL VARIABLES =====
        // Declared inside method, block, or constructor
        // Must be initialized before use
        String department = "IT";           // local variable
        int employeeId = 1001;               // local variable
        double bonus = salary * 0.10;        // local variable
        
        System.out.println("   Local Variables (inside method):");
        System.out.println("   • department : " + department);
        System.out.println("   • employeeId : " + employeeId);
        System.out.println("   • bonus      : " + bonus);
    }
    
    // Method with parameters (parameters are also local variables)
    public void updateSalary(double newSalary) {
        // newSalary is a parameter (local to this method)
        this.salary = newSalary;
        System.out.println("   Salary updated to: " + salary);
    }
    
    public static void main(String[] args) {
        System.out.println("=== VARIABLES IN JAVA ===\n");
        
        System.out.println("DEFINITION: A variable is a container that holds data");
        System.out.println("           during program execution.\n");
        
        System.out.println("THREE KINDS OF VARIABLES:\n");
        
        // 1. STATIC VARIABLES
        System.out.println("1. STATIC VARIABLES (Class level):");
        System.out.println("   • Declared with 'static' keyword");
        System.out.println("   • Shared by all objects of the class");
        System.out.println("   • Accessed using class name");
        System.out.println("   • Example: companyName, employeeCount");
        System.out.println("\n   Static variables values:");
        System.out.println("   • companyName : " + Q10_Variables.companyName);
        System.out.println("   • CEO         : " + Q10_Variables.CEO);
        System.out.println("   • employeeCount: " + Q10_Variables.employeeCount);
        
        System.out.println("\n----------------------------------------\n");
        
        // Creating objects to demonstrate instance variables
        System.out.println("2. INSTANCE VARIABLES (Object level):");
        System.out.println("   • Declared inside class but outside methods");
        System.out.println("   • Each object has its own copy");
        System.out.println("   • Accessed through object reference");
        
        // Creating objects (instance variables get values)
        Q10_Variables emp1 = new Q10_Variables("Alice", 30, 50000);
        Q10_Variables emp2 = new Q10_Variables("Bob", 25, 45000);
        
        System.out.println("\n   emp1 instance variables:");
        System.out.println("   • name   : " + emp1.name);
        System.out.println("   • age    : " + emp1.age);
        System.out.println("   • salary : " + emp1.salary);
        
        System.out.println("\n   emp2 instance variables:");
        System.out.println("   • name   : " + emp2.name);
        System.out.println("   • age    : " + emp2.age);
        System.out.println("   • salary : " + emp2.salary);
        
        System.out.println("\n----------------------------------------\n");
        
        // 3. LOCAL VARIABLES
        System.out.println("3. LOCAL VARIABLES (Method level):");
        System.out.println("   • Declared inside methods, blocks, or constructors");
        System.out.println("   • Must be initialized before use");
        System.out.println("   • Exist only within the method");
        
        System.out.println("\n   Calling emp1.displayInfo():");
        emp1.displayInfo();
        
        System.out.println("\n----------------------------------------\n");
        
        // Parameters
        System.out.println("4. PARAMETERS (Special local variables):");
        System.out.println("   • Variables in method declaration");
        System.out.println("   • Receive values when method is called");
        
        System.out.println("\n   Calling emp1.updateSalary(55000):");
        emp1.updateSalary(55000);
        
        System.out.println("\n=== SUMMARY ===");
        System.out.println("┌─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│  Local Variable │ Instance Var    │  Static Var     │");
        System.out.println("├─────────────────┼─────────────────┼─────────────────┤");
        System.out.println("│ Inside methods  │ Inside class    │ Inside class    │");
        System.out.println("│ No default value│ Has default val │ Has default val │");
        System.out.println("│ Method scope    │ Object scope    │ Class scope     │");
        System.out.println("│ Created when    │ Created when    │ Created when    │");
        System.out.println("│ method called   │ object created  │ class loaded    │");
        System.out.println("└─────────────────┴─────────────────┴─────────────────┘");
    }
}