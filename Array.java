// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Arrays;
import java.util.Scanner;

public class Array {
   public Array() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      int[] var2 = new int[5];

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var2[var3] = var1.nextInt();
      }

      System.out.println("Array in java" + Arrays.toString(var2));
   }
}