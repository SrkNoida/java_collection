package org.example.collections;

public class SingltonDesignPattern {

   public static SingltonDesignPattern object;

   private SingltonDesignPattern(){}

    private static SingltonDesignPattern getInstance(){

       if(object == null){
           synchronized (SingltonDesignPattern.class){
               if(object == null){
                   object = new SingltonDesignPattern();
               }
           }
       }
       return object;
    }

    public static void main(String arg[]){

        SingltonDesignPattern obj1 = SingltonDesignPattern.getInstance();
        SingltonDesignPattern obj2 = SingltonDesignPattern.getInstance();

        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());

    }
}
