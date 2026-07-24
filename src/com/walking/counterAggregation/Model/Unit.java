package com.walking.counterAggregation.Model;

// Перечисления единиц измерений
public enum Unit {

    CUBIC_METERS("куб. м."),
    KILOWATT("кВт");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
