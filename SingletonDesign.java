package org.example.collections;

import com.sun.source.tree.SynchronizedTree;

public class SingletonDesign {

   private static SingletonDesign object;
   private SingletonDesign(){}

   public static SingletonDesign getInstance(){

      if(object==null){
         synchronized (SingletonDesign.class){
            if(object==null){
               object = new SingletonDesign();
            }
         }
      }
      return object;
   }

   public static void main(String arg[]){
      SingletonDesign obj1 = SingletonDesign.getInstance();
      SingletonDesign obj2 = SingletonDesign.getInstance();

      System.out.println(obj1.hashCode());
      System.out.println(obj2.hashCode());
   }
}
