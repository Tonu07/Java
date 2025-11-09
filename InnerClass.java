import java.util.Scanner;
class A{
private int ax;
public A(int ax){
this.ax=ax;
}
class B{
    private int bx;
    public B(int bx){
        this.bx=bx;
    }
    public void sum(){
        System.out.println("The sum="+(ax+bx));
    }
}
}
public class InnerClass {
    public static void main(String args[]){
       A.B b=new A(10).new  B(30);
       b.sum();
    }
}
