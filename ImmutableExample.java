package org.example.collections;

public final class ImmutableExample {

    private final String panCard;

    public ImmutableExample(String panCard){
        this.panCard = panCard;
    }

    public static void main(String arg[]){
        ImmutableExample obj = new ImmutableExample("AWAPV4348J");
        System.out.println(obj.panCard);
    }
}
