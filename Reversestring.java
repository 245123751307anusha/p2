public class ReverseString {
    public static void main(String[] args) {
        String originalStr = "Java";
        String reversedStr = "";

        for (int i = originalStr.length() - 1; i >= 0; i--) {
            reversedStr += originalStr.charAt(i);
        }

        System.out.println("Original string: " + originalStr);
        System.out.println("Reversed string: " + reversedStr);
    }
}
