/**
 * Question 4: By giving code examples, give two ways of writing comments in java
 * Answer: There are two types of comments in Java
 */

public class Q04_CommentsExample {
    public static void main(String[] args) {
        
        // EXAMPLE 1: Single-line comment
        // This is a single-line comment
        // Everything after // on this line is ignored by the compiler
        System.out.println("Single-line comment example: // This is a comment");
        
        // EXAMPLE 2: Multi-line comment
        /* This is a multi-line comment
           It can span multiple lines
           Everything between /* and */ is ignored */
        System.out.println("Multi-line comment example: /* This is a comment */");
        
        // EXAMPLE 3: Documentation comment (bonus)
        /**
         * This is a documentation comment
         * Used for generating JavaDoc documentation
         * Starts with /** and ends with *​/
         */
        System.out.println("Documentation comment example: /** This is JavaDoc */");
    }
}