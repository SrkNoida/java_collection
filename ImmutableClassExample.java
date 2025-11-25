package org.example.collections;

public final class ImmutableClassExample {

    private final String panCard;

    public ImmutableClassExample(String panCard){
        this.panCard = panCard;
    }

    public static void main(String arg[]){
        ImmutableClassExample obj = new ImmutableClassExample("ABC123456");
        System.out.println(obj.panCard);
    }

}
