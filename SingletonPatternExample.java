package org.example.collections;

public class SingletonPatternExample {

    private static SingletonPatternExample object;

    private SingletonPatternExample(){}

    public static SingletonPatternExample getInstance(){
        if(object==null){
            synchronized (SingletonPatternExample.class){
                if(object==null){
                    object = new SingletonPatternExample();
                }
            }
        }
        return  object;
    }
    public static void main(String arg[]){
        SingletonPatternExample obj1 = SingletonPatternExample.getInstance();
        SingletonPatternExample obj2 = SingletonPatternExample.getInstance();

        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());
    }
}
