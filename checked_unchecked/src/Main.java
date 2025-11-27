
import java.io.*;
public class Main {
//    static void fun1(){
//       try
//       {
//           System.out.println(10/0);
//       }catch (Exception e) {
//           System.out.println(e.getMessage());
////          stack of the function call
//           e.printStackTrace();
//       }
//    }

//Cheked exception
static void fun1(){
//must handle using a try and catch
//    FileInputStream s=new FileInputStream("my.txt");

}
    static void fun2(){
        fun1();
    }
    static  void fun3(){
        fun2();
    }
    public static void main(String[] args) {
 fun3();

    }
}