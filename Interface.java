interface AI{
    void printA();
}
interface BI{
    void printB();
}
interface CI{
    void printC();
}
class A implements AI{
    public void printA(){
        System.out.println("Under A");
    }
}
class B extends A{
    public void printB(){
        super.printA();
        System.out.println("Under B");
    }
}
class C extends B{
    public void printC(){
        super.printB();
        System.out.println("Under C");
    }
}
public class Interface{
    public static void main(String args[]){
        C d=new C();
        d.printC();
    }
}
