package com.calculator.server;

import com.calculator.common.CalculatorService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerApplication {
    
    private static final int RMI_PORT = 1099;
    private static final String SERVICE_NAME = "CalculatorService";
    
    public static void main(String[] args) {
        System.out.println("Starting Calculator RPC Server...");
        
        try {
            // Create the calculator service
            CalculatorService service = new CalculatorServiceImpl();
            
            // Create RMI registry
            System.out.println("Creating RMI Registry on port " + RMI_PORT);
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            
            // Bind the service
            System.out.println("Binding Calculator Service to registry");
            registry.rebind(SERVICE_NAME, service);
            
            System.out.println("=================================================");
            System.out.println("  Calculator RPC Server is now running");
            System.out.println("  Port: " + RMI_PORT);
            System.out.println("  Service: " + SERVICE_NAME);
            System.out.println("  Press Enter to stop the server");
            System.out.println("=================================================");
            
            // Keep server running
            System.in.read();
            
            System.out.println("\nShutting down server...");
            System.out.println("Server stopped successfully");
            
        } catch (Exception e) {
            System.err.println("Failed to start server: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
