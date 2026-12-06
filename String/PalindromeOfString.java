package String;

import java.util.Scanner;
// Using StringBuilder Class
public class PalindromeOfString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str);
        String stb = new StringBuilder(str).reverse().toString();
        System.out.println(stb);
        if (str.equals(stb)) {
            System.out.println("str " + str + " is palindrome of stb " + stb);
        }
        else {

            System.out.println("is not palindrome");
        }
    }
}
