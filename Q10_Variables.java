/**
 * Question 1: Discuss the Java characteristics
 * Answer: Java has the following key characteristics:
 */

public class Q01_JavaCharacteristics {
    public static void main(String[] args) {
        System.out.println("=== JAVA CHARACTERISTICS ===\n");
        
        String[][] characteristics = {
            {"1. Platform Independent", "Java code runs on any device with JVM - 'Write Once, Run Anywhere'"},
            {"2. Object-Oriented", "Everything in Java is based on objects and classes"},
            {"3. Robust", "Strong memory management, exception handling, type checking"},
            {"4. Secure", "No explicit pointers, bytecode verification, security manager"},
            {"5. Multithreaded", "Can perform multiple tasks simultaneously"},
            {"6. Portable", "Same bytecode works across different platforms"},
            {"7. High Performance", "Just-In-Time (JIT) compilation makes it fast"},
            {"8. Dynamic", "Supports dynamic class loading and reflection"},
            {"9. Distributed", "Built for networking and distributed computing"},
            {"10. Simple", "Easy to learn, removes complex features like pointers"}
        };
        
        for (String[] characteristic : characteristics) {
            System.out.println(characteristic[0]);
            System.out.println("   → " + characteristic[1]);
            System.out.println();
        }
    }
}