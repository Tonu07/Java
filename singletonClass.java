import java.awt.Point;
class login{
  private static login obj=null;
  private login(){
    System.out.println("Object created successfully");
  }
  public static login get(){
    if(obj==null){
      obj=new login();
    }
    else{
      System.out.println("Object has created before");
    }
    return obj;
  }
}
    public class singletonClass {
    public static void main(String args[]){
//login sc=new login(); its not possible as cont is private
//So we have to create anonymous object
login s=login.get();
login s2=login.get();
/*if(s=s2){
    System.out.println("Both equal");

    }*/
    
}
    }
