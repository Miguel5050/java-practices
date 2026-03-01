/**
 * Question 2: List 2 examples of java editors
 * Answer: Here are examples of Java editors/IDEs
 */

public class Q02_JavaEditors {
    public static void main(String[] args) {
        System.out.println("=== JAVA EDITORS (IDEs) ===\n");
        
        String[] editors = {
            "1. Eclipse - Free, open-source IDE",
            "2. IntelliJ IDEA - Popular IDE by JetBrains",
            "3. NetBeans - Apache's free IDE",
            "4. VS Code - Lightweight editor with Java extensions",
            "5. BlueJ - Great for beginners"
        };
        
        System.out.println("Main Java Editors:");
        for (int i = 0; i < 2; i++) {
            System.out.println(editors[i]);
        }
        
        System.out.println("\nOther editors include:");
        for (int i = 2; i < editors.length; i++) {
            System.out.println(editors[i]);
        }
    }
}