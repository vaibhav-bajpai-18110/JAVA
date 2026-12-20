
class Shift {
    public static void main(String[] args) {

        // Original number
        int a = 20;

        System.out.println("Original Number: " + a);

        
        // 1. LEFT SHIFT OPERATOR (<<)

        // Left shift mein bits left side move hoti hain.
        // Right side mein empty positions par 0 fill hota hai.
        // Har 1 shift se positive number generally 2 se multiply hota hai.

        System.out.println("\n--- LEFT SHIFT ---");

        System.out.println("20 << 1 = " + (a << 1));
        // 20 * 2 = 40

        System.out.println("20 << 2 = " + (a << 2));
        // 20 * 4 = 80

        System.out.println("20 << 3 = " + (a << 3));
        // 20 * 8 = 160


        
        // 2. RIGHT SHIFT OPERATOR (>>)
        

        // Right shift mein bits right side move hoti hain.
        // Left side mein sign bit fill hoti hai.
        // Positive number ke liye sign bit 0 hoti hai.
        // Har 1 shift se positive number generally 2 se divide hota hai.

        System.out.println("\n--- RIGHT SHIFT ---");

        System.out.println("20 >> 1 = " + (a >> 1));
        // 20 / 2 = 10

        System.out.println("20 >> 2 = " + (a >> 2));
        // 20 / 4 = 5

        System.out.println("20 >> 3 = " + (a >> 3));
        // 20 / 8 = 2


        
        // 3. UNSIGNED RIGHT SHIFT (>>>)
        

        // Ye bhi bits ko right side shift karta hai.
        // Lekin left side mein hamesha 0 fill karta hai.
        // Positive number ke liye iska result >> jaisa hi hota hai.

        System.out.println("\n--- UNSIGNED RIGHT SHIFT ---");

        System.out.println("20 >>> 1 = " + (a >>> 1));
        // Output: 10

        System.out.println("20 >>> 2 = " + (a >>> 2));
        // Output: 5


        
        // 4. NEGATIVE NUMBER EXAMPLE
        

        // Negative number par >> aur >>> ka difference samajhte hain.

        int b = -8;

        System.out.println("\n--- NEGATIVE NUMBER ---");

        System.out.println("-8 >> 1 = " + (b >> 1));
        // Sign bit preserve hoti hai.
        // Output: -4

        System.out.println("-8 >>> 1 = " + (b >>> 1));
        // Left side mein 0 fill hota hai.
        // Output: 2147483644


        
        // 5. FINAL COMPARISON
        

        System.out.println("\n--- COMPARISON ---");

        System.out.println("Left Shift: " + (a << 1));
        System.out.println("Right Shift: " + (a >> 1));
        System.out.println("Unsigned Right Shift: " + (a >>> 1));

    }
}
