package com.calculator.client;

import com.calculator.common.CalculatorService;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Configuration for the RPC Client.
 * Configures RMI connection.
 */
public class ClientConfig {
    
    private static final String SERVER_HOST = "localhost";
    private static final int RMI_PORT = 1099;
    private static final String SERVICE_NAME = "CalculatorService";
    
    /**
     * Creates a connection to the remote Calculator Service.
     */
    public static CalculatorService connectToServer() throws RemoteException, NotBoundException {
        System.out.println("[CLIENT] Connecting to RPC Server at " + SERVER_HOST + ":" + RMI_PORT + "...");
        
        // Locate the RMI registry
        Registry registry = LocateRegistry.getRegistry(SERVER_HOST, RMI_PORT);
        
        // Lookup the calculator service
        CalculatorService service = (CalculatorService) registry.lookup(SERVICE_NAME);
        
        // Test connection
        service.ping();
        System.out.println("[CLIENT] Successfully connected to Calculator Service");
        
        return service;
    }
}
