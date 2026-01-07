package com.calculator.server;

import com.calculator.common.WorkerService;

import java.math.BigInteger;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Worker implementation that performs distributed Karatsuba multiplication.
 * Implements the divide-and-conquer algorithm recursively.
 */
public class WorkerServiceImpl extends UnicastRemoteObject implements WorkerService {
    
    private final int workerID;
    private static final int KARATSUBA_THRESHOLD = 10; // Switch to standard multiply below this
    
    public WorkerServiceImpl(int workerID) throws RemoteException {
        super();
        this.workerID = workerID;
        System.out.println("Worker " + workerID + " initialized (Karatsuba Algorithm)");
    }
    
    @Override
    public String karatsubaMultiply(String x, String y, int depth) throws RemoteException {
        logIndented(depth, "Worker " + workerID + " executing Karatsuba: " + x + " × " + y);
        
        BigInteger num1 = new BigInteger(x);
        BigInteger num2 = new BigInteger(y);
        
        // Base case: use standard multiplication for small numbers
        if (num1.toString().length() < KARATSUBA_THRESHOLD || 
            num2.toString().length() < KARATSUBA_THRESHOLD) {
            BigInteger result = num1.multiply(num2);
            logIndented(depth, "Worker " + workerID + " → Base case result: " + result);
            return result.toString();
        }
        
        // Karatsuba algorithm
        int n = Math.max(num1.toString().length(), num2.toString().length());
        int m = n / 2;
        
        // Split numbers: x = a*10^m + b, y = c*10^m + d
        BigInteger powerOf10 = BigInteger.TEN.pow(m);
        
        BigInteger a = num1.divide(powerOf10);  // high
        BigInteger b = num1.mod(powerOf10);     // low
        BigInteger c = num2.divide(powerOf10);  // high
        BigInteger d = num2.mod(powerOf10);     // low
        
        logIndented(depth, "Worker " + workerID + " split: a=" + a + ", b=" + b + ", c=" + c + ", d=" + d);
        
        // Recursively compute three products
        BigInteger ac = new BigInteger(karatsubaMultiply(a.toString(), c.toString(), depth + 1));
        BigInteger bd = new BigInteger(karatsubaMultiply(b.toString(), d.toString(), depth + 1));
        BigInteger abcd = new BigInteger(karatsubaMultiply(
            a.add(b).toString(), 
            c.add(d).toString(), 
            depth + 1
        ));
        
        // Combine: ac*10^(2m) + (abcd - ac - bd)*10^m + bd
        BigInteger result = ac.multiply(BigInteger.TEN.pow(2 * m))
            .add(abcd.subtract(ac).subtract(bd).multiply(powerOf10))
            .add(bd);
        
        logIndented(depth, "Worker " + workerID + " → Result: " + result);
        return result.toString();
    }
    
    @Override
    public String multiplyHigh(String x, String y, int depth) throws RemoteException {
        logIndented(depth, "Worker " + workerID + " computing HIGH (ac): " + x + " × " + y);
        String result = karatsubaMultiply(x, y, depth + 1);
        logIndented(depth, "Worker " + workerID + " → HIGH result: " + result);
        return result;
    }
    
    @Override
    public String multiplyLow(String x, String y, int depth) throws RemoteException {
        logIndented(depth, "Worker " + workerID + " computing LOW (bd): " + x + " × " + y);
        String result = karatsubaMultiply(x, y, depth + 1);
        logIndented(depth, "Worker " + workerID + " → LOW result: " + result);
        return result;
    }
    
    @Override
    public String multiplyMiddle(String x, String y, int depth) throws RemoteException {
        logIndented(depth, "Worker " + workerID + " computing MIDDLE (a+b)(c+d): " + x + " × " + y);
        String result = karatsubaMultiply(x, y, depth + 1);
        logIndented(depth, "Worker " + workerID + " → MIDDLE result: " + result);
        return result;
    }
    
    @Override
    public String add(String a, String b) throws RemoteException {
        BigInteger num1 = new BigInteger(a);
        BigInteger num2 = new BigInteger(b);
        BigInteger result = num1.add(num2);
        System.out.println("Worker " + workerID + " add: " + a + " + " + b + " = " + result);
        return result.toString();
    }
    
    @Override
    public String subtract(String a, String b) throws RemoteException {
        BigInteger num1 = new BigInteger(a);
        BigInteger num2 = new BigInteger(b);
        BigInteger result = num1.subtract(num2);
        System.out.println("Worker " + workerID + " subtract: " + a + " - " + b + " = " + result);
        return result.toString();
    }
    
    private void logIndented(int depth, String message) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + message);
    }
    
    @Override
    public boolean ping() throws RemoteException {
        return true;
    }
    
    @Override
    public int getWorkerID() throws RemoteException {
        return workerID;
    }
}
