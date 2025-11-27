interface A{
 void  Show();
}
interface B extends A{}
interface C extends A{}
class D implements B,C{
    public void Show(){
        System.out.println("Solve a Dimond problem");
    }
}
public class Main {
    public static void main(String[] args) {
//A obj=new D();
//obj.Show();
        D ob=new D();
        ob.Show();;

    }
}