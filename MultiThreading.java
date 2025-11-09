
class A extends Thread{
    //Thread  is built in Thread
    //Special method in Thread class run.its a abstract method 
    public void run(){
         for(int i=0;i<3;i++){
System.out.println("Thread running"+i);
    }
}
}
class B extends Thread{
      public void run(){
         for(int i=0;i<3;i++){
System.out.println("Word proccessing Thread running"+i);
    }
}
}
class c extends Thread{
      public void run(){
System.out.println("Word proccessing Thread running");
    }
}
public class MultiThreading{
    public static void main(String[]args){
A a=new A();
a.start();
//method of thread class //start ei method run ache
B b=new B();
b.start();
    }
}