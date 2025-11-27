

abstract class supe{
        public supe(){
            System.out.println("Super connstructor ");
        }
       abstract public void math1();
    public void math2(){
        System.out.println("meth2 base");
    }
}
class child extends supe{
    child(){
        System.out.println("Base connstructor ");
    }
    public void math1(){
        System.out.println("meth1 derived");
    }

}
public class Main {
    public static void main(String[] args) {
//  supe g=new supe() ;
   child c=new child();
   c.math1();
        c.math2();
    }
}