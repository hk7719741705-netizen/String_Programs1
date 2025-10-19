public class PalindromeCheck {
    public static void main(String[] args) {
        String str = "madam";
        String rev = new StringBuilder(str).reverse().toString();

        if (str.equalsIgnoreCase(rev))
            System.out.println(str + " is Palindrome");
        else
            System.out.println(str + " is not Palindrome");
    }
}
