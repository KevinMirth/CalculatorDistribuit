package com.calculator.client;

import com.calculator.common.CalculatorService;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientApplication {
    
    private static final String SERVER_HOST = "localhost";
    private static final int RMI_PORT = 1099;
    private static final String SERVICE_NAME = "CalculatorService";
    
    public static void main(String[] args) {
        System.out.println("Starting Calculator RPC Client...");
        
        try {
            // Locate the RMI registry
            System.out.println("Connecting to RPC Server at " + SERVER_HOST + ":" + RMI_PORT);
            Registry registry = LocateRegistry.getRegistry(SERVER_HOST, RMI_PORT);
            
            // Lookup the calculator service
            CalculatorService service = (CalculatorService) registry.lookup(SERVICE_NAME);
            
            // Test connection
            service.ping();
            System.out.println("Successfully connected to Calculator Service");
            
            // Create and start UI
            CalculatorUI calculatorUI = new CalculatorUI(service);
            calculatorUI.start();
            
            System.out.println("Client terminated");
            
        } catch (RemoteException e) {
            System.err.println("\n[X] ERROR: Cannot connect to the server!");
            System.err.println("Please make sure the server is running on localhost:1099");
            System.exit(1);
            
        } catch (NotBoundException e) {
            System.err.println("\n[X] ERROR: Calculator service not found on the server!");
            System.err.println("Please check the server configuration.");
            System.exit(1);
            
        } catch (Exception e) {
            System.err.println("\n[X] ERROR: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
