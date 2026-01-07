package com.calculator.server;

import com.calculator.common.CalculatorService;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Configuration for the RPC Server.
 * Configures RMI registry.
 */
public class ServerConfig {
    
    private static final int RMI_PORT = 1099;
    private static final String SERVICE_NAME = "CalculatorService";
    
    /**
     * Creates and starts the RMI server.
     */
    public static Registry startServer() throws RemoteException {
        System.out.println("[SERVER] Creating Calculator Service...");
        CalculatorService calculatorService = new CalculatorServiceImpl();
        
        System.out.println("[SERVER] Creating RMI Registry on port " + RMI_PORT + "...");
        Registry registry = LocateRegistry.createRegistry(RMI_PORT);
        
        System.out.println("[SERVER] Binding Calculator Service to registry with name: " + SERVICE_NAME);
        registry.rebind(SERVICE_NAME, calculatorService);
        
        System.out.println("[SERVER] RMI Registry successfully configured");
        return registry;
    }
}
