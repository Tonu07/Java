import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
public class arrayList{
    public static void main(String args[]){
ArrayList<String>fruits=new ArrayList<>(Arrays.asList("mango","Apple","Banana"));
fruits.add("jackfruit");
System.out.println("The list:"+fruits);
System.out.println("The first element="+fruits.get(0));
fruits.remove(0);
System.out.println("the list :"+fruits);
System.out.println("The sizeof list="+fruits.size());
System.out.println("The list using toString :"+fruits.toString());
fruits.sort(null);
System.out.println("The list in Accending order:"+fruits);
fruits.clear();
System.out.println("The list after using clear:"+fruits);
    }
}
