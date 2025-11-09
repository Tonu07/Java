import java.awt.Point;
public class AnnonymousObject{
    
    public static void main(String args[]){
        Point p1=new Point(2,4);
        Point p2=new Point(6,8);
        System.out.println(MyPoint(p1,p2));
    }
    public static Point MyPoint(Point p1,Point p2){
               int x=(p1.x+p2.x)/2;
               int  y=(p1.y+p2.y)/2;
               return new Point(x,y);
    }
}
