package String;

public class PalindromeOfStringUsingForLoop {
    public static void main(String[] args) {
        String str = "level";
        String reverse = "";
        for(int i=str.length()-1; i>=0; i--)
        {
           reverse = reverse + str.charAt(i);
        }
        if(str.equalsIgnoreCase(reverse)){

            System.out.println("Palindrome");
        }
        else{
            System.out.println("not Palindrome!" );
        }
    }
}
