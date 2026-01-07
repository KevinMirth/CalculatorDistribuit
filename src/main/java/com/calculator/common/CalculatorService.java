package com.calculator.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Remote interface for the Calculator Service.
 * Defines the contract for mathematical operations available via RPC.
 */
public interface CalculatorService extends Remote {
    
    /**
     * Adds two numbers.
     * @param a First operand
     * @param b Second operand
     * @return Sum of a and b
     * @throws RemoteException if remote communication fails
     */
    double add(double a, double b) throws RemoteException;
    
    /**
     * Subtracts second number from first.
     * @param a First operand
     * @param b Second operand
     * @return Difference of a and b
     * @throws RemoteException if remote communication fails
     */
    double subtract(double a, double b) throws RemoteException;
    
    /**
     * Multiplies two numbers.
     * @param a First operand
     * @param b Second operand
     * @return Product of a and b
     * @throws RemoteException if remote communication fails
     */
    double multiply(double a, double b) throws RemoteException;
    
    /**
     * Divides first number by second.
     * @param a First operand (dividend)
     * @param b Second operand (divisor)
     * @return Quotient of a and b
     * @throws RemoteException if remote communication fails
     * @throws ArithmeticException if b is zero
     */
    double divide(double a, double b) throws RemoteException, ArithmeticException;
    
    /**
     * Raises a number to a power.
     * @param base The base number
     * @param exponent The exponent
     * @return base raised to the power of exponent
     * @throws RemoteException if remote communication fails
     */
    double power(double base, double exponent) throws RemoteException;
    
    /**
     * Calculates the square root of a number.
     * @param value The number
     * @return Square root of the value
     * @throws RemoteException if remote communication fails
     * @throws IllegalArgumentException if value is negative
     */
    double sqrt(double value) throws RemoteException, IllegalArgumentException;
    
    /**
     * Calculates the modulus (remainder) of division.
     * @param a First operand
     * @param b Second operand
     * @return Remainder of a divided by b
     * @throws RemoteException if remote communication fails
     * @throws ArithmeticException if b is zero
     */
    double modulus(double a, double b) throws RemoteException, ArithmeticException;
    
    /**
     * Checks if the server is alive and responding.
     * @return true if server is operational
     * @throws RemoteException if remote communication fails
     */
    boolean ping() throws RemoteException;
}
