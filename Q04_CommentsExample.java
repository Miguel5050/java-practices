/**
 * Question 9: Explain two kinds of data types available in Java
 * Answer: Primitive and Reference data types
 */

public class Q09_DataTypes {
    public static void main(String[] args) {
        System.out.println("=== DATA TYPES IN JAVA ===\n");
        
        System.out.println("1. PRIMITIVE DATA TYPES (8 types)\n");
        
        // Integer types
        System.out.println("   INTEGER TYPES:");
        byte byteVar = 127;                 // 1 byte, -128 to 127
        short shortVar = 32767;              // 2 bytes, -32,768 to 32,767
        int intVar = 2147483647;             // 4 bytes, -2^31 to 2^31-1
        long longVar = 9223372036854775807L; // 8 bytes, -2^63 to 2^63-1
        
        System.out.println("   • byte   : " + byteVar + " (1 byte, -128 to 127)");
        System.out.println("   • short  : " + shortVar + " (2 bytes, -32,768 to 32,767)");
        System.out.println("   • int    : " + intVar + " (4 bytes, most common)");
        System.out.println("   • long   : " + longVar + " (8 bytes, needs L suffix)");
        
        // Floating point types
        System.out.println("\n   FLOATING POINT TYPES:");
        float floatVar = 3.14159f;           // 4 bytes, needs f suffix
        double doubleVar = 3.14159265359;    // 8 bytes, default for decimals
        
        System.out.println("   • float  : " + floatVar + " (4 bytes, needs f suffix)");
        System.out.println("   • double : " + doubleVar + " (8 bytes, default)");
        
        // Other types
        System.out.println("\n   OTHER TYPES:");
        char charVar = 'A';                  // 2 bytes, single character
        boolean boolVar = true;               // 1 bit, true or false
        
        System.out.println("   • char   : " + charVar + " (2 bytes, Unicode character)");
        System.out.println("   • boolean: " + boolVar + " (1 bit, true/false)");
        
        System.out.println("\n2. REFERENCE DATA TYPES\n");
        
        // String (class)
        String strVar = "Hello Java";
        
        // Array
        int[] arrVar = {1, 2, 3, 4, 5};
        
        // Object (of a class)
        Q09_DataTypes objVar = new Q09_DataTypes();
        
        System.out.println("   • String  : " + strVar + " (class for text)");
        System.out.println("   • Array   : " + java.util.Arrays.toString(arrVar) + " (collection of same type)");
        System.out.println("   • Object  : " + objVar + " (instance of a class)");
        System.out.println("   • Interface, Enum, etc.");
        
        System.out.println("\n=== KEY DIFFERENCES ===");
        System.out.println("┌───────────────────────┬─────────────────────────┐");
        System.out.println("│    Primitive Types     │    Reference Types      │");
        System.out.println("├───────────────────────┼─────────────────────────┤");
        System.out.println("│ Store actual values    │ Store addresses         │");
        System.out.println("│ Fixed size             │ Variable size           │");
        System.out.println("│ Stored in stack        │ Stored in heap          │");
        System.out.println("│ Fast access            │ Slower access           │");
        System.out.println("│ Cannot call methods    │ Can call methods        │");
        System.out.println("│ Default values         │ Default is null         │");
        System.out.println("└───────────────────────┴─────────────────────────┘");
    }
}