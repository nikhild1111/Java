
class rectanle{
    private double length;
    private double breadth;
    public double getLength(){
        return length;
    }

    public double getBreadth(){
        return breadth;
    }
    public void setlength(double l){
        length=l;
    }
    public void setBreadth(double b){
        breadth=b;
    }
}

public class Main {
    public static void main(String[] args) {
            rectanle r=new rectanle();
//            r.length; //error
//        r.bredth; //error
            r.setlength(10.5);
            r.setBreadth(45.6);
          System.out.println(r.getLength());
        System.out.println(r.getBreadth());
    }
}