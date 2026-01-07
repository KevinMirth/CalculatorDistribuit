package com.calculator.client;

import com.calculator.common.CalculatorService;
import com.calculator.common.Operation;

import java.rmi.RemoteException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorUI {
    
    private final CalculatorService calculatorService;
    private final Scanner scanner;
    
    public CalculatorUI(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        printWelcomeBanner();
        
        boolean running = true;
        while (running) {
            try {
                printMenu();
                int choice = getUserChoice();
                
                if (choice == 0) {
                    running = false;
                    printGoodbyeMessage();
                } else {
                    processOperation(choice);
                }
                
            } catch (InputMismatchException e) {
                System.out.println("\n[X] Invalid input! Please enter a number.");
                scanner.nextLine();
            } catch (RemoteException e) {
                System.out.println("\n[X] Error: Unable to communicate with server.");
            } catch (Exception e) {
                System.out.println("\n[X] An unexpected error occurred: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    private void printWelcomeBanner() {
        System.out.println("\n================================================");
        System.out.println("     DISTRIBUTED CALCULATOR CLIENT");
        System.out.println("     Connected to RPC Server");
        System.out.println("================================================");
    }
    
    private void printMenu() {
        System.out.println("\n------------------------------------------------");
        System.out.println("  OPERATIONS:");
        System.out.println("------------------------------------------------");
        System.out.println("  1. Addition         (+)");
        System.out.println("  2. Subtraction      (-)");
        System.out.println("  3. Multiplication   (*)");
        System.out.println("  4. Division         (/)");
        System.out.println("  5. Power            (^)");
        System.out.println("  6. Square Root      (sqrt)");
        System.out.println("  7. Modulus          (%)");
        System.out.println("  0. Exit");
        System.out.println("------------------------------------------------");
        System.out.print("\n> Choose operation: ");
    }
    
    private int getUserChoice() {
        return scanner.nextInt();
    }
    
    private void processOperation(int choice) throws RemoteException {
        switch (choice) {
            case 1 -> performBinaryOperation(Operation.ADD);
            case 2 -> performBinaryOperation(Operation.SUBTRACT);
            case 3 -> performBinaryOperation(Operation.MULTIPLY);
            case 4 -> performBinaryOperation(Operation.DIVIDE);
            case 5 -> performBinaryOperation(Operation.POWER);
            case 6 -> performUnaryOperation(Operation.SQRT);
            case 7 -> performBinaryOperation(Operation.MODULUS);
            default -> System.out.println("\n[X] Invalid choice! Please select a valid option.");
        }
    }
    
    private void performBinaryOperation(Operation operation) throws RemoteException {
        System.out.print("\n> Enter first number: ");
        double a = scanner.nextDouble();
        
        System.out.print("> Enter second number: ");
        double b = scanner.nextDouble();
        
        try {
            double result = switch (operation) {
                case ADD -> calculatorService.add(a, b);
                case SUBTRACT -> calculatorService.subtract(a, b);
                case MULTIPLY -> calculatorService.multiply(a, b);
                case DIVIDE -> calculatorService.divide(a, b);
                case POWER -> calculatorService.power(a, b);
                case MODULUS -> calculatorService.modulus(a, b);
                default -> throw new IllegalStateException("Unsupported operation: " + operation);
            };
            
            printResult(a, operation.getSymbol(), b, result);
            
        } catch (ArithmeticException e) {
            System.out.println("\n[X] Error: " + e.getMessage());
        }
    }
    
    private void performUnaryOperation(Operation operation) throws RemoteException {
        System.out.print("\n> Enter number: ");
        double value = scanner.nextDouble();
        
        try {
            double result = switch (operation) {
                case SQRT -> calculatorService.sqrt(value);
                default -> throw new IllegalStateException("Unsupported operation: " + operation);
            };
            
            printUnaryResult(operation.getSymbol(), value, result);
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n[X] Error: " + e.getMessage());
        }
    }
    
    private void printResult(double a, String operator, double b, double result) {
        System.out.println("\n------------------------------------------------");
        System.out.printf("  %.4f %s %.4f = %.6f%n", a, operator, b, result);
        System.out.println("------------------------------------------------");
    }
    
    private void printUnaryResult(String operator, double value, double result) {
        System.out.println("\n------------------------------------------------");
        System.out.printf("  %s%.4f = %.6f%n", operator, value, result);
        System.out.println("------------------------------------------------");
    }
    
    private void printGoodbyeMessage() {
        System.out.println("\n================================================");
        System.out.println("     Thank you for using the calculator!");
        System.out.println("     Goodbye!");
        System.out.println("================================================\n");
    }
}
