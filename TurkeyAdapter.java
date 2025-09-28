package com.patterns.adapter;

public class TurkeyAdapter implements Duck {
    
    private final Turkey turkey; 
    private static final int FLY_MULTIPLIER = 5; 

    public TurkeyAdapter(Turkey turkey) {
        this.turkey = turkey;
    }

    public void quack() {
        turkey.gobble();
    }

    public void fly() {
        for (int i = 0; i < FLY_MULTIPLIER; i++) {
            turkey.flyShortDistance();
        }
    }
}