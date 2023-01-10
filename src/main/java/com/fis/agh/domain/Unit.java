package com.fis.agh.domain;

public class Unit {
    private final String abbreviation;

    public Unit(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    @Override
    public String toString() {
        return abbreviation;
    }
}
