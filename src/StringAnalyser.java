public class StringAnalyser {
    public static void reverseString(String input) {
        StringBuilder sb = new StringBuilder(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + sb.reverse().toString());
    }

    public static void demonstrateMutability() {
        String s = "Hello";
        StringBuilder sb = new StringBuilder("Hello");
        StringBuffer sbuf = new StringBuffer("Hello");

        // String is immutable
        s.concat(" World");
        System.out.println("String (immutable) after concat: " + s);

        // StringBuilder and StringBuffer mutable
        sb.append(" World");
        sbuf.append(" World");
        System.out.println("StringBuilder (mutable) after append: " + sb);
        System.out.println("StringBuffer (mutable) after append: " + sbuf);
    }

    public static void stringMethodsDemo() {
        String sample = "HDFC Life";
        System.out.println("charAt(0): " + sample.charAt(0));
        System.out.println("substring(0,4): " + sample.substring(0,4));
        System.out.println("indexOf('Life'): " + sample.indexOf("Life"));
        System.out.println("equals(\"HDFClife\"): " + sample.equals("HDFClife"));
        System.out.println("compareTo(\"HDFC Life\"): " + sample.compareTo("HDFC Life"));
    }

}

