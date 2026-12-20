
class typeCastingTypeConversion {
    public static void main(String[] args) {

        // 1. Implicit Type Conversion (Widening)
        int a = 100;
        double b = a;

        System.out.println("Type Conversion:");
        System.out.println("Integer value: " + a);
        System.out.println("Double value: " + b);


        // 2. Explicit Type Casting (Narrowing)
        double x = 25.75;
        int y = (int) x;

        System.out.println("\nType Casting:");
        System.out.println("Double value: " + x);
        System.out.println("Integer value: " + y);


        // 3. Integer to Character
        int num = 65;
        char ch = (char) num;

        System.out.println("\nInteger to Character:");
        System.out.println(ch);


        // 4. Character to Integer
        char letter = 'A';
        int ascii = letter;

        System.out.println("\nCharacter to Integer:");
        System.out.println(ascii);


        // 5. Type Promotion
        byte p = 10;
        byte q = 20;

        int result = p + q;

        System.out.println("\nType Promotion:");
        System.out.println(result);
    }
}
