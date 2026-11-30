package String;


// using for loop

public class ReverseStringUsingLoop {
    public static void main(String[] args) {
        
    
    String str = "hello";
    String reversedString = "";

    for(int index = str.length()-1; index>=0; index--)
    {
        reversedString = reversedString + str.charAt(index);
    }
    System.out.println(reversedString);

} 
}

