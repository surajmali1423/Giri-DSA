
package in.striker.Basics;

public class StringsBasic {

    public static void main(String[] args) {

        // CASE 1: String concatenation at compile time

        String s1 = "Ja" + "va";
        String s2 = "Java";

        System.out.println(s1 == s2); // true

        // Reason:
        // Both are String literals.
        // Java combines "Ja" + "va" during compile time.
        // So, both variables point to the same "Java" object
        // inside the String Constant Pool.
        // == compares references, not content.


        // CASE 2: String concatenation at runtime

        String s3 = "Hello";
        String s4 = s3 + " World";
        String s5 = "Hello World";

        System.out.println(s4 == s5); // false

        // Reason:
        // Here, s3 is a variable, so concatenation happens
        // at runtime.
        // The resulting String is a separate object.
        // s5 refers to the String Pool object.
        // Both have the same content but different references.
        // Therefore, == returns false.


        // CASE 3: Assigning one String reference to another

        String s6 = "Hello";
        String s7 = s6;

        System.out.println(s6 == s7); // true

        // Reason:
        // s7 = s6 copies the reference, not the object.
        // Both variables point to the same String object.
        // Therefore, == returns true.


        // CASE 4: Reassigning a String variable

        String s8 = "Hello";
        s8 = "World";

        System.out.println(s8); // World

        // Reason:
        // String is immutable, meaning its original content
        // cannot be modified after object creation.
        // Initially, s8 points to "Hello".
        // After reassignment, s8 points to "World".
        // The original "Hello" object remains unchanged.
        // We are changing the reference, not the String object.


        // CASE 5: Creating a String using the new keyword

        String s9 = new String("Hello");
        String s10 = "Hello";

        System.out.println(s9 == s10); // false

        // Reason:
        // new String("Hello") explicitly creates a new
        // String object in heap memory.
        // s10 refers to the String Pool object.
        // Both objects contain "Hello", but their references
        // are different.
        // Therefore, == returns false.


        // CASE 6: Creating two separate String objects

        String s11 = new String("Java");
        String s12 = new String("Java");

        System.out.println(s11 == s12); // false

        // Reason:
        // Every new String() creates a separate String object.
        // s11 and s12 point to two different objects.
        // Their content is the same, but their references
        // are different.
        // Therefore, == returns false.


        // CASE 7: Comparing String content using equals()

        System.out.println(s11.equals(s12)); // true

        // Reason:
        // equals() compares the actual content of Strings.
        // Both contain "Java", so the result is true.
        // In interviews, remember:
        // == compares references.
        // equals() compares content.


        // CASE 8: Understanding String immutability

        String s13 = "Hello";

        s13.concat(" World");

        System.out.println(s13); // Hello

        // Reason:
        // concat() does not modify the original String.
        // It returns a new String object.
        // Since we did not assign the returned value,
        // s13 still points to "Hello".


        // CASE 9: Storing the concatenated String

        String s14 = "Hello";

        s14 = s14.concat(" World");

        System.out.println(s14); // Hello World

        // Reason:
        // concat() creates and returns a new String.
        // We assign the returned String to s14.
        // Now s14 points to the new String object.
        // The original "Hello" object is unchanged.


        // CASE 10: Understanding String intern()

        String s15 = new String("Java");
        String s16 = s15.intern();
        String s17 = "Java";

        System.out.println(s16 == s17); // true

        // Reason:
        // intern() returns the canonical String reference
        // from the String Constant Pool.
        // s16 and s17 now point to the same pooled object.
        // Therefore, == returns true.

    }
}
