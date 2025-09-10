public class StringReverser {
    public static void main(String[] args) {
        String original = "Hello World";
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reverseStringRecursive(original));
    }

    public static String reverseStringRecursive(String str) {
        if (str.length() == 1 || str.isEmpty()) return str;
        return reverseStringRecursive(str.substring(1)) + str.charAt(0);
    }
}