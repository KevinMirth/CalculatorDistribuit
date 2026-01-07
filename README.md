# Calculator Distribuit - Distributed Calculator with RPC

A distributed calculator application that uses RPC (Remote Procedure Call) and Spring Dependency Injection to perform mathematical operations on a remote server.

## 📋 Features

- **RPC Communication**: Uses Java RMI (Remote Method Invocation) for client-server communication
- **Spring Dependency Injection**: Fully integrated with Spring Framework for IoC and DI
- **Multiple Operations**: 
  - Addition (+)
  - Subtraction (-)
  - Multiplication (*)
  - Division (/)
  - Power (^)
  - Square Root (√)
  - Modulus (%)
- **Error Handling**: Robust error handling for division by zero, negative square roots, etc.
- **Logging**: Comprehensive logging using SLF4J and Logback
- **Clean Architecture**: Separation of concerns with client, server, and common packages

## 🏗️ Architecture

```
├── common/              # Shared interfaces and models
│   ├── CalculatorService.java    # Remote service interface
│   └── Operation.java             # Operation enumeration
├── server/              # Server-side implementation
│   ├── ServerApplication.java     # Server entry point
│   ├── ServerConfig.java          # Spring configuration
│   └── CalculatorServiceImpl.java # Service implementation
└── client/              # Client-side implementation
    ├── ClientApplication.java     # Client entry point
    ├── ClientConfig.java          # Spring configuration
    └── CalculatorUI.java          # User interface
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher

### Building the Project

**Option 1: Using the provided batch script (Windows):**
```bash
compile.bat
```

**Option 2: Manual compilation:**
```bash
javac -encoding UTF-8 -d bin -sourcepath src\main\java src\main\java\com\calculator\common\*.java src\main\java\com\calculator\server\*.java src\main\java\com\calculator\client\*.java
```

### Running the Application

**1. Start the Server:**

Double-click `run-server.bat` or run in terminal:
```bash
java -cp bin com.calculator.server.ServerApplication
```

You should see:
```
=================================================
  Calculator RPC Server is now running
  Port: 1099
  Service: CalculatorService
  Press Enter to stop the server
=================================================
```

**2. Start the Client (in new terminal or new window):**

Double-click `run-client.bat` or run in terminal:
```bash
java -cp bin com.calculator.client.ClientApplication
```

The application uses port 1099 for RMI communication, with all operations executed remotely on the server and results displayed on the client!

Once the client is running, you'll see an interactive menu:

```
┌────────────────────────────────────────────────┐
│  OPERATIONS:                                   │
├────────────────────────────────────────────────┤
│  1. Addition         (+)                       │
│  2. Subtraction      (-)                       │
│  3. Multiplication   (*)                       │
│  4. Division         (/)                       │
│  5. Power            (^)                       │
│  6. Square Root      (√)                       │
│  7. Modulus          (%)                       │
│  0. Exit                                       │
└────────────────────────────────────────────────┘
```

### Example Session

```
➤ Choose operation: 1
➤ Enter first number: 25
➤ Enter second number: 17

┌────────────────────────────────────────────────┐
│  25.0000 + 17.0000 = 42.000000                 │
└────────────────────────────────────────────────┘
```

## 🔧 Configuration

### Server Configuration
- **Port**: 1099 (default RMI port)
- **Service Name**: CalculatorService
- **Host**: localhost

To change the configuration, modify the constants in:
- `ServerConfig.java` for server settings
- `ClientConfig.java` for client connection settings

### Logging Configuration

Logs are stored in the `logs/` directory:
- `server.log` - Server operations
- `client.log` - Client operations

Configure logging in `src/main/resources/logback.xml`

## 🧪 Testing

To test the application:

1. Start the server
2. Start the client
3. Perform various calculations
4. Check server terminal to see operation execution logs
5. Check `logs/` directory for detailed logs

## 📚 Spring DI Implementation

This project demonstrates several Spring DI concepts:

- **@Configuration**: Configuration classes for Spring context
- **@Bean**: Bean definitions for service components
- **@Service**: Service layer annotations
- **Constructor Injection**: Dependencies injected through constructors
- **Interface-based Design**: Loose coupling through interfaces

## 🛠️ Technologies Used

- **Java 17**: Core programming language
- **Spring Framework 6.0.11**: Dependency Injection and IoC
- **Java RMI**: Remote Method Invocation for RPC
- **SLF4J + Logback**: Logging framework
- **Maven**: Build and dependency management

## 📖 How It Works

1. **Server Startup**:
   - Spring initializes the application context
   - `CalculatorServiceImpl` is instantiated and registered as RMI service
   - RMI registry is created and bound to port 1099

2. **Client Connection**:
   - Client looks up the RMI registry
   - Retrieves the remote `CalculatorService` stub
   - Spring manages the service proxy as a bean

3. **Operation Execution**:
   - Client calls method on service interface
   - RMI serializes the request and sends to server
   - Server executes the operation
   - Result is serialized and returned to client
   - Client displays the result

## 🔐 Error Handling

The application handles:
- **RemoteException**: Network or RMI communication errors
- **ArithmeticException**: Division by zero, modulus by zero
- **IllegalArgumentException**: Square root of negative numbers
- **InputMismatchException**: Invalid user input

## 📝 Notes

- The server must be started before the client
- The server runs until you press Enter
- Both applications use Spring's ApplicationContext for dependency management
- All mathematical operations are executed on the server side
- The client only handles UI and displays results

## 👨‍💻 Author

Created as part of the Distributed Systems course project.

## 📄 License

This project is created for educational purposes.
