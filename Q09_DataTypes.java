/**
 * Question 6: What is a method? Explain two types and how created/called
 */

public class Q06_MethodsExample {
    
    // Instance variables
    private String message;
    
    // Constructor
    public Q06_MethodsExample() {
        this.message = "Hello from Q06_MethodsExample";
    }
    
    // ===== USER-DEFINED METHODS =====
    
    // 1. Method with return value and parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    // 2. Method without return value (void)
    public void displayMessage() {
        System.out.println(message);
    }
    
    // 3. Method with multiple parameters
    public String concatenate(String str1, String str2) {
        return str1 + " " + str2;
    }
    
    // 4. Static method (can be called without object)
    public static void printInfo() {
        System.out.println("This is a static method");
    }
    
    // 5. Method overloading (same name, different parameters)
    public int multiply(int a, int b) {
        return a * b;
    }
    
    public double multiply(double a, double b) {
        return a * b;
    }
    
    public static void main(String[] args) {
        System.out.println("=== METHODS IN JAVA ===\n");
        
        // PART 1: TYPES OF METHODS
        System.out.println("1. PREDEFINED (BUILT-IN) METHODS:");
        System.out.println("   • System.out.println() - prints to console");
        System.out.println("   • Math.max(10, 20) = " + Math.max(10, 20));
        System.out.println("   • String.length() - gets string length");
        System.out.println("   • Integer.parseInt() - converts string to int");
        
        System.out.println("\n2. USER-DEFINED METHODS:");
        System.out.println("   • Methods created by programmer");
        System.out.println("   • Examples below:\n");
        
        // Creating an object to call instance methods
        Q06_MethodsExample obj = new Q06_MethodsExample();
        
        // PART 2: CREATING AND CALLING METHODS
        System.out.println("=== METHOD CREATION AND CALLING ===\n");
        
        System.out.println("METHOD CREATION (SYNTAX):");
        System.out.println("returnType methodName(parameterType parameterName) {");
        System.out.println("    // method body");
        System.out.println("    return value; // if returnType is not void");
        System.out.println("}\n");
        
        System.out.println("METHOD CALLING:");
        System.out.println("• For instance methods: objectName.methodName(arguments)");
        System.out.println("• For static methods: ClassName.methodName(arguments)\n");
        
        // Calling user-defined methods
        System.out.println("Calling user-defined methods:");
        
        // Calling add method
        int sum = obj.add(15, 25);
        System.out.println("obj.add(15, 25) = " + sum);
        
        // Calling displayMessage method
        System.out.print("obj.displayMessage() = ");
        obj.displayMessage();
        
        // Calling concatenate method
        String result = obj.concatenate("Java", "Programming");
        System.out.println("obj.concatenate('Java', 'Programming') = " + result);
        
        // Calling static method
        System.out.print("Q06_MethodsExample.printInfo() = ");
        Q06_MethodsExample.printInfo();
        
        // Calling overloaded methods
        System.out.println("\nMethod Overloading (same name, different parameters):");
        System.out.println("obj.multiply(5, 3) = " + obj.multiply(5, 3));
        System.out.println("obj.multiply(5.5, 3.2) = " + obj.multiply(5.5, 3.2));
    }
}