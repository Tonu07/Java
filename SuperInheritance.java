import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;
class A{
    int x;
    public A(){
        x=0;
    }
    public A(int x){
        System.out.println("Parameterized contractor of A");
        this.x=x;
    }
    public int getx(){
        return (x+10);
    }
}
class B extends A{
     int x=20;
     public B(){
     }
     public B(int x,int y){
         super(x);
        this.x=y;
         System.out.println("Parameterized contractor of B");
     }
public int getx(){
    System.out.println("The value of x in class A ="+super.x);
    System.out.println("The value of x in class A from getx()="+super.getx());
     System.out.println("The value of x in class A from getx()="+super.getx());
        return (x+10);
    }
}
public class SuperInheritance{
    public static void main(String args[]){
        B b=new B();
       System.out.println("The value of x in class B="+b.getx());
    }
    B b2=new B(30,40);
}

