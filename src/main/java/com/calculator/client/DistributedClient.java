package com.calculator.client;

import com.calculator.common.WorkerService;

import java.math.BigInteger;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.*;

/**
 * Distributed Karatsuba Calculator Client.
 * Coordinates multiple workers for parallel Karatsuba multiplication.
 */
public class DistributedClient {
    
    private static final String SERVER_HOST = "localhost";
    private final List<WorkerService> workers = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    
    public DistributedClient() {
        connectToWorkers();
    }
    
    private void connectToWorkers() {
        System.out.println("Connecting to distributed workers...");
        
        // Connect to 3 workers on different ports
        int[] ports = {1099, 1100, 1101};
        
        for (int i = 0; i < ports.length; i++) {
            try {
                int workerID = i + 1;
                Registry registry = LocateRegistry.getRegistry(SERVER_HOST, ports[i]);
                WorkerService worker = (WorkerService) registry.lookup("WorkerService" + workerID);
                
                // Test connection
                worker.ping();
                workers.add(worker);
                System.out.println("  [OK] Connected to Worker " + workerID + " on port " + ports[i]);
                
            } catch (Exception e) {
                System.err.println("  [FAIL] Could not connect to Worker " + (i+1) + " on port " + ports[i]);
                System.err.println("         Make sure the worker is running!");
            }
        }
        
        if (workers.isEmpty()) {
            System.err.println("\nNo workers available! Please start at least one worker.");
            System.exit(1);
        }
        
        System.out.println("\nConnected to " + workers.size() + " worker(s)");
    }
    
    public void start() {
        printWelcomeBanner();
        
        boolean running = true;
        while (running) {
            try {
                printMenu();
                int choice = scanner.nextInt();
                
                if (choice == 0) {
                    running = false;
                    printGoodbyeMessage();
                } else {
                    processOperation(choice);
                }
                
            } catch (Exception e) {
                System.out.println("\n[X] Error: " + e.getMessage());
                scanner.nextLine(); // Clear buffer
            }
        }
        
        scanner.close();
    }
    
    private void printWelcomeBanner() {
        System.out.println("\n========================================================");
        System.out.println("     DISTRIBUTED KARATSUBA CALCULATOR");
        System.out.println("     Using " + workers.size() + " Workers for Parallel Computation");
        System.out.println("     Algorithm: Divide-and-Conquer O(n^1.585)");
        System.out.println("========================================================");
    }
    
    private void printMenu() {
        System.out.println("\n--------------------------------------------------------");
        System.out.println("  OPERATIONS:");
        System.out.println("--------------------------------------------------------");
        System.out.println("  1. Karatsuba Multiplication (Distributed)");
        System.out.println("  2. Simple Addition");
        System.out.println("  3. Simple Subtraction");
        System.out.println("  0. Exit");
        System.out.println("--------------------------------------------------------");
        System.out.print("\n> Choose operation: ");
    }
    
    private void processOperation(int choice) throws Exception {
        switch (choice) {
            case 1 -> performDistributedKaratsuba();
            case 2 -> performSimpleOperation("Addition", (w, a, b) -> w.add(a, b));
            case 3 -> performSimpleOperation("Subtraction", (w, a, b) -> w.subtract(a, b));
            default -> System.out.println("\n[X] Invalid choice!");
        }
    }
    
    private void performDistributedKaratsuba() throws Exception {
        System.out.print("\n> Enter first number: ");
        String x = scanner.next();
        
        System.out.print("> Enter second number: ");
        String y = scanner.next();
        
        // Validate input
        try {
            new BigInteger(x);
            new BigInteger(y);
        } catch (NumberFormatException e) {
            System.out.println("[X] Invalid number format!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println(">>> DISTRIBUTED KARATSUBA MULTIPLICATION <<<");
        System.out.println("=".repeat(60));
        System.out.println("Multiplying: " + x + " x " + y);
        System.out.println("Using " + workers.size() + " workers in parallel...\n");
        
        long startTime = System.currentTimeMillis();
        
        String result = distributedKaratsubaMultiply(x, y);
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println(">>> RESULT <<<");
        System.out.println("=".repeat(60));
        System.out.println(x + " x " + y);
        System.out.println("= " + result);
        System.out.println("\nComputed by: " + workers.size() + " workers in parallel");
        System.out.println("Algorithm: Karatsuba (Divide-and-Conquer)");
        System.out.println("Time taken: " + duration + " ms");
        System.out.println("=".repeat(60));
    }
    
    private String distributedKaratsubaMultiply(String x, String y) throws Exception {
        BigInteger num1 = new BigInteger(x);
        BigInteger num2 = new BigInteger(y);
        
        // Base case - use Worker 1 directly
        if (num1.toString().length() < 10 || num2.toString().length() < 10) {
            System.out.println(">>> Small numbers, using Worker 1 directly");
            return workers.get(0).karatsubaMultiply(x, y, 0);
        }
        
        // Split numbers for Karatsuba algorithm
        int n = Math.max(num1.toString().length(), num2.toString().length());
        int m = n / 2;
        
        BigInteger powerOf10 = BigInteger.TEN.pow(m);
        
        BigInteger a = num1.divide(powerOf10);  // high
        BigInteger b = num1.mod(powerOf10);     // low
        BigInteger c = num2.divide(powerOf10);  // high
        BigInteger d = num2.mod(powerOf10);     // low
        
        System.out.println(">>> Master splitting numbers:");
        System.out.println("    a (high of x) = " + a);
        System.out.println("    b (low of x)  = " + b);
        System.out.println("    c (high of y) = " + c);
        System.out.println("    d (low of y)  = " + d);
        System.out.println("\n>>> Distributing 3 sub-problems to workers...\n");
        
        // Create executor for parallel execution
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Submit three Karatsuba tasks in parallel
        Future<String> futureAC = executor.submit(() -> {
            System.out.println(">>> Worker 1 starting: ac = " + a + " x " + c);
            return workers.get(0 % workers.size()).multiplyHigh(a.toString(), c.toString(), 0);
        });
        
        Future<String> futureBD = executor.submit(() -> {
            System.out.println(">>> Worker 2 starting: bd = " + b + " x " + d);
            return workers.get(1 % workers.size()).multiplyLow(b.toString(), d.toString(), 0);
        });
        
        Future<String> futureABCD = executor.submit(() -> {
            BigInteger ab = a.add(b);
            BigInteger cd = c.add(d);
            System.out.println(">>> Worker 3 starting: (a+b)(c+d) = " + ab + " x " + cd);
            return workers.get(2 % workers.size()).multiplyMiddle(ab.toString(), cd.toString(), 0);
        });
        
        // Collect results
        System.out.println("\n>>> Waiting for workers to complete...\n");
        
        String acResult = futureAC.get();
        System.out.println(">>> Worker 1 completed: ac = " + acResult);
        
        String bdResult = futureBD.get();
        System.out.println(">>> Worker 2 completed: bd = " + bdResult);
        
        String abcdResult = futureABCD.get();
        System.out.println(">>> Worker 3 completed: (a+b)(c+d) = " + abcdResult);
        
        executor.shutdown();
        
        // Master aggregates results using Karatsuba formula
        System.out.println("\n>>> Master aggregating results using Karatsuba formula:");
        System.out.println("    Result = ac*10^" + (2*m) + " + ((a+b)(c+d) - ac - bd)*10^" + m + " + bd");
        
        BigInteger ac = new BigInteger(acResult);
        BigInteger bd = new BigInteger(bdResult);
        BigInteger abcd = new BigInteger(abcdResult);
        
        BigInteger result = ac.multiply(BigInteger.TEN.pow(2 * m))
            .add(abcd.subtract(ac).subtract(bd).multiply(powerOf10))
            .add(bd);
        
        return result.toString();
    }
    
    private void performSimpleOperation(String opName, StringOperation operation) throws Exception {
        System.out.print("\n> Enter first number: ");
        String a = scanner.next();
        
        System.out.print("> Enter second number: ");
        String b = scanner.next();
        
        // Use first available worker
        WorkerService worker = workers.get(0);
        System.out.println("\n>>> Sending " + opName + " to Worker 1...");
        
        String result = operation.execute(worker, a, b);
        
        System.out.println("\n------------------------------------------------");
        System.out.println("  Result: " + result);
        System.out.println("------------------------------------------------");
    }
    
    private void printGoodbyeMessage() {
        System.out.println("\n========================================================");
        System.out.println("     Thank you for using Karatsuba Calculator!");
        System.out.println("     Goodbye!");
        System.out.println("========================================================\n");
    }
    
    @FunctionalInterface
    interface StringOperation {
        String execute(WorkerService worker, String a, String b) throws Exception;
    }
    
    public static void main(String[] args) {
        System.out.println("Starting Distributed Calculator Client...");
        
        try {
            DistributedClient client = new DistributedClient();
            client.start();
            
            System.out.println("Client terminated");
            
        } catch (Exception e) {
            System.err.println("\n[X] ERROR: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
