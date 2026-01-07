package com.calculator.server;

import com.calculator.common.WorkerService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Worker Server Application.
 * Starts a worker that can perform distributed calculations.
 */
public class WorkerApplication {
    
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java WorkerApplication <workerID> <port>");
            System.err.println("Example: java WorkerApplication 1 1099");
            System.exit(1);
        }
        
        int workerID = Integer.parseInt(args[0]);
        int port = Integer.parseInt(args[1]);
        String serviceName = "WorkerService" + workerID;
        
        System.out.println("Starting Worker " + workerID + " on port " + port + "...");
        
        try {
            // Create the worker service
            WorkerService service = new WorkerServiceImpl(workerID);
            
            // Create or get RMI registry
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(port);
                System.out.println("Created new RMI Registry on port " + port);
            } catch (Exception e) {
                registry = LocateRegistry.getRegistry(port);
                System.out.println("Using existing RMI Registry on port " + port);
            }
            
            // Bind the service
            System.out.println("Binding " + serviceName + " to registry");
            registry.rebind(serviceName, service);
            
            System.out.println("=================================================");
            System.out.println("  Worker " + workerID + " is now running");
            System.out.println("  Port: " + port);
            System.out.println("  Service: " + serviceName);
            System.out.println("  Press Enter to stop the worker");
            System.out.println("=================================================");
            
            // Keep server running
            System.in.read();
            
            System.out.println("\nShutting down Worker " + workerID + "...");
            System.out.println("Worker stopped successfully");
            
        } catch (Exception e) {
            System.err.println("Failed to start Worker " + workerID + ": " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
