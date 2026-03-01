/**
 * Question 7: When do we use the following symbols? \n \t \r
 * Answer: These are escape sequences used in strings
 */

public class Q07_EscapeSequences {
    public static void main(String[] args) {
        System.out.println("=== ESCAPE SEQUENCES IN JAVA ===\n");
        
        System.out.println("1. \\n - NEWLINE");
        System.out.println("   Purpose: Moves cursor to the next line");
        System.out.println("   Example: \"Hello\\nWorld\"");
        System.out.println("   Output:");
        System.out.println("   Hello\n   World");
        
        System.out.println("\n2. \\t - TAB");
        System.out.println("   Purpose: Inserts a tab space");
        System.out.println("   Example: \"Name:\\tJohn\"");
        System.out.println("   Output:");
        System.out.println("   Name:\tJohn");
        System.out.println("   Age:\t25");
        
        System.out.println("\n3. \\r - CARRIAGE RETURN");
        System.out.println("   Purpose: Moves cursor to beginning of line");
        System.out.println("   Example: \"12345\\rABCDE\"");
        System.out.println("   Output:");
        System.out.println("   12345\rABCDE");
        
        System.out.println("\n=== PRACTICAL APPLICATIONS ===\n");
        
        // Creating a simple table using \t
        System.out.println("USING \\t TO CREATE A TABLE:");
        System.out.println("Product\tPrice\tQuantity");
        System.out.println("Apple\t$1.50\t10");
        System.out.println("Banana\t$0.75\t15");
        System.out.println("Orange\t$1.25\t8");
        
        // Using \n for formatting
        System.out.println("\nUSING \\n FOR MULTILINE TEXT:");
        System.out.println("Line 1\nLine 2\nLine 3");
        
        // All escape sequences in Java
        System.out.println("\n=== OTHER ESCAPE SEQUENCES ===");
        System.out.println("\\\" - Double quote: \"Hello\"");
        System.out.println("\\' - Single quote: \'Hello\'");
        System.out.println("\\\\ - Backslash: C:\\Program Files\\Java");
        System.out.println("\\b - Backspace: Hello\b World");
    }
}