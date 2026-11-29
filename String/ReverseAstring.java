package String;

// reverse a string using string builder 

public class ReverseAstring {
    public static void main(String [] args) {
        String str = "kasdaha";
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Given String" +str+ "Reversed: " +reversed);
    }
}
