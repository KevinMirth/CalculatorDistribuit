package com.calculator.server;

import com.calculator.common.CalculatorService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorServiceImpl extends UnicastRemoteObject implements CalculatorService {
    
    private static final double EPSILON = 1e-10;
    
    public CalculatorServiceImpl() throws RemoteException {
        super();
        System.out.println("Calculator Service initialized");
    }
    
    @Override
    public double add(double a, double b) throws RemoteException {
        System.out.println("Executing: " + a + " + " + b);
        double result = a + b;
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double subtract(double a, double b) throws RemoteException {
        System.out.println("Executing: " + a + " - " + b);
        double result = a - b;
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double multiply(double a, double b) throws RemoteException {
        System.out.println("Executing: " + a + " * " + b);
        double result = a * b;
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double divide(double a, double b) throws RemoteException, ArithmeticException {
        System.out.println("Executing: " + a + " / " + b);
        
        if (Math.abs(b) < EPSILON) {
            System.out.println("ERROR: Division by zero attempted");
            throw new ArithmeticException("Division by zero is not allowed");
        }
        
        double result = a / b;
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double power(double base, double exponent) throws RemoteException {
        System.out.println("Executing: " + base + " ^ " + exponent);
        double result = Math.pow(base, exponent);
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double sqrt(double value) throws RemoteException, IllegalArgumentException {
        System.out.println("Executing: sqrt(" + value + ")");
        
        if (value < 0) {
            System.out.println("ERROR: Attempted to calculate square root of negative number");
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
        
        double result = Math.sqrt(value);
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public double modulus(double a, double b) throws RemoteException, ArithmeticException {
        System.out.println("Executing: " + a + " % " + b);
        
        if (Math.abs(b) < EPSILON) {
            System.out.println("ERROR: Modulus by zero attempted");
            throw new ArithmeticException("Modulus by zero is not allowed");
        }
        
        double result = a % b;
        System.out.println("Result: " + result);
        return result;
    }
    
    @Override
    public boolean ping() throws RemoteException {
        return true;
    }
}
