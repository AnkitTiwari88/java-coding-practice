package String;

/*
 * StringBuilder:
 * A mutable (changeable) class used to create and modify strings efficiently.
 * Unlike String, it allows operations such as append(), insert(), delete(),
 * and reverse() without creating a new object every time.
 *
 * Here, StringBuilder is used to reverse the string using the reverse() method.
 * 
 * // StringBuilder is a mutable string class. It is faster than String for modifications because it changes the same object instead of creating new ones.
 */

public class ReverseAstring {
    public static void main(String [] args) {
        String str = "kasdaha";
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Given String" +str+ "Reversed: " +reversed);
    }
}
