
class base{
    base(String name){
        System.out.println("Parent Constructor: " + name);
    }
    public void show(){
        System.out.println("Base mthod ");
    }
}

class child extends  base{
    child(String name) {
        super(name); // ✅ Calls Parent constructor with `name` argument
        System.out.println("Child Constructor");
    }
    @Override

    public void show(){

        System.out.println("Dirived class ");
        super.show();
        System.out.println("You can call super up for overrided method");
    }
}

public class Main {
    public static void main(String[] args) {
        base c=new child("nikhil");
        c.show();
    }
}