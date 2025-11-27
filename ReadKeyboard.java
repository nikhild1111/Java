import java.lang.*;
import java.util.*;
public class ReadKeyboard
{

public static void main(String arg[]){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
System.out.println("Num iS " +a);
System.out.println("Enter line ");
// here in the buffer new line charector is present whcih submit the string so use 
  sc.nextLine(); // Consume the newline character left by nextInt()

String b=sc.nextLine();
System.out.println("string iS " +b);

}
}
