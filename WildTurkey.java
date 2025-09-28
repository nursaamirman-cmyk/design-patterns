package com.patterns.adapter;
public class WildTurkey implements Turkey {
    public void gobble() {
        System.out.println("Gobble gobble!");
    }
    public void flyShortDistance() {
        System.out.println("I'm flying a short distance.");
    }
}