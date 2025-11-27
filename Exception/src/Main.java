


public class Main {
    public static void main(String[] args) {
         int a=10;
         int b=0;
         int c;
         try {
             c=a/b;
             System.out.println(c);

         }catch (ArithmeticException e){
             System.out.println(e.getMessage());
         }
         catch (Exception e){
             System.out.println(e.getMessage());
         }


         System.out.println("bye");

    }
}