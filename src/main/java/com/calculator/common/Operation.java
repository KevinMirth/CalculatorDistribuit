package com.calculator.common;

/**
 * Enumeration of supported calculator operations.
 */
public enum Operation {
    ADD("+", "Addition"),
    SUBTRACT("-", "Subtraction"),
    MULTIPLY("*", "Multiplication"),
    DIVIDE("/", "Division"),
    POWER("^", "Power"),
    SQRT("√", "Square Root"),
    MODULUS("%", "Modulus");
    
    private final String symbol;
    private final String description;
    
    Operation(String symbol, String description) {
        this.symbol = symbol;
        this.description = description;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public String getDescription() {
        return description;
    }
    
    @Override
    public String toString() {
        return symbol + " - " + description;
    }
}
