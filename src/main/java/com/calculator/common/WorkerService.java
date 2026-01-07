package com.calculator.common;

import java.math.BigInteger;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Worker service interface for distributed Karatsuba multiplication.
 * Each worker performs partial calculations in the divide-and-conquer algorithm.
 */
public interface WorkerService extends Remote {
    
    /**
     * Performs Karatsuba multiplication for large numbers.
     * This implements the recursive divide-and-conquer algorithm.
     * 
     * @param x First number as string
     * @param y Second number as string
     * @param depth Recursion depth for tracking
     * @return Result as string
     */
    String karatsubaMultiply(String x, String y, int depth) throws RemoteException;
    
    /**
     * Computes high × high part (ac in Karatsuba).
     */
    String multiplyHigh(String x, String y, int depth) throws RemoteException;
    
    /**
     * Computes low × low part (bd in Karatsuba).
     */
    String multiplyLow(String x, String y, int depth) throws RemoteException;
    
    /**
     * Computes middle term (a+b)(c+d) in Karatsuba.
     */
    String multiplyMiddle(String x, String y, int depth) throws RemoteException;
    
    /**
     * Simple addition for aggregation.
     */
    String add(String a, String b) throws RemoteException;
    
    /**
     * Simple subtraction for aggregation.
     */
    String subtract(String a, String b) throws RemoteException;
    
    /**
     * Checks if worker is alive.
     */
    boolean ping() throws RemoteException;
    
    /**
     * Gets worker ID.
     */
    int getWorkerID() throws RemoteException;
}
