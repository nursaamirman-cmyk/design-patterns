package com.patterns.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        Turkey wildTurkey = new WildTurkey();

        Duck turkeyAdapter = new TurkeyAdapter(wildTurkey); 

        System.out.println("Testing the Adapted Turkey (Client expects a Duck):");
        testDuck(turkeyAdapter);

        System.out.println("\nTesting the Real Turkey (direct interface):");
        wildTurkey.gobble();
        wildTurkey.flyShortDistance();
    }

    static void testDuck(Duck duck) {
        System.out.print("Quack (Adapter calls gobble): ");
        duck.quack();
        System.out.print("Fly (Adapter calls flyShortDistance 5 times): ");
        duck.fly();
    }
}
