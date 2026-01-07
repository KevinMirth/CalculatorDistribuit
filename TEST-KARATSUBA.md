# Distributed Karatsuba Calculator - Test Guide

## ✅ Implementare Finalizată!

Sistemul folosește algoritmul **Karatsuba** pentru înmulțire distribuită pe 3 workers.

## Arhitectură

```
Master Client (DistributedClient)
        |
        |--- Splits x = a*10^m + b, y = c*10^m + d
        |
        +----> Worker 1 (port 1099): Calculates ac = multiplyHigh(a, c)
        |
        +----> Worker 2 (port 1100): Calculates bd = multiplyLow(b, d)
        |
        +----> Worker 3 (port 1101): Calculates (a+b)(c+d) = multiplyMiddle(a+b, c+d)
        |
        |<---- Master agregează: ac*10^(2m) + ((a+b)(c+d) - ac - bd)*10^m + bd
```

## Caracteristici

- **Algoritm**: Karatsuba (Divide-and-Conquer)
- **Complexitate**: O(n^1.585) vs O(n^2) pentru multiplicare clasică
- **Workers**: 3 servere RMI care lucrează în paralel
- **Tehnologie**: Java RMI (Remote Method Invocation)
- **Numere mari**: Suportă numere arbitrar de mari (BigInteger)

## Cum să pornești sistemul

### Pas 1: Pornește toate workers (OBLIGATORIU)

```batch
start-all-workers.bat
```

Sau manual:
```batch
run-worker1.bat
run-worker2.bat
run-worker3.bat
```

### Pas 2: Pornește clientul

```batch
run-distributed-client.bat
```

## Teste Recomandate

### Test 1: Numere medii
```
First number: 123456
Second number: 123456
Expected result: 15241383936
```

### Test 2: Numere mai mari (exemplul tău)
```
First number: 1234567
Second number: 1234567
Expected result: 1524155677489
```

### Test 3: Numere foarte mari
```
First number: 12345678901234567890
Second number: 98765432109876543210
Expected result: 1219326311370217952237463801112635269900
```

## Ce se întâmplă în fundal

Pentru `1234567 × 1234567`:

1. **Master split**:
   - n = 7 cifre
   - m = 3 (jumătate)
   - a = 1234 (high), b = 567 (low)
   - c = 1234 (high), d = 567 (low)

2. **Worker 1**: Calculează ac = 1234 × 1234 = 1522756
3. **Worker 2**: Calculează bd = 567 × 567 = 321489
4. **Worker 3**: Calculează (a+b)(c+d) = 1801 × 1801 = 3243601

5. **Master agregează**:
   ```
   result = ac × 10^6 + ((a+b)(c+d) - ac - bd) × 10^3 + bd
   result = 1522756 × 1000000 + (3243601 - 1522756 - 321489) × 1000 + 321489
   result = 1522756000000 + 1399356000 + 321489
   result = 1524155677489 ✓
   ```

## Fiecare worker recursiv aplică Karatsuba!

Când Worker 1 primește 1234 × 1234:
- Split: 12 × 12, 34 × 34, (12+34) × (12+34)
- Recursiv până la threshold (10 cifre)
- La final: multiply direct pentru numere mici

## Avantaje Karatsuba

### Multiplicare Clasică
```
1234567 × 1234567
= 49 înmulțiri de cifre individuale (7×7)
= O(n²) = O(49)
```

### Multiplicare Karatsuba
```
1234567 × 1234567
= Split recursiv în 3 sub-probleme (nu 4!)
= O(n^log₂(3)) = O(n^1.585)
= ~23 operații (în loc de 49)
```

**Economisire: ~53% mai puține operații!**

## Output așteptat

```
========================================================
     DISTRIBUTED KARATSUBA CALCULATOR
     Using 3 Workers for Parallel Computation
     Algorithm: Divide-and-Conquer O(n^1.585)
========================================================

--------------------------------------------------------
  OPERATIONS:
--------------------------------------------------------
  1. Karatsuba Multiplication (Distributed)
  2. Simple Addition
  3. Simple Subtraction
  0. Exit
--------------------------------------------------------

> Choose operation: 1

> Enter first number: 1234567
> Enter second number: 1234567

============================================================
>>> DISTRIBUTED KARATSUBA MULTIPLICATION <<<
============================================================
Multiplying: 1234567 x 1234567
Using 3 workers in parallel...

>>> Master splitting numbers:
    a (high of x) = 1234
    b (low of x)  = 567
    c (high of y) = 1234
    d (low of y)  = 567

>>> Distributing 3 sub-problems to workers...

>>> Worker 1 starting: ac = 1234 x 1234
>>> Worker 2 starting: bd = 567 x 567
>>> Worker 3 starting: (a+b)(c+d) = 1801 x 1801

>>> Waiting for workers to complete...

>>> Worker 1 completed: ac = 1522756
>>> Worker 2 completed: bd = 321489
>>> Worker 3 completed: (a+b)(c+d) = 3243601

>>> Master aggregating results using Karatsuba formula:
    Result = ac*10^6 + ((a+b)(c+d) - ac - bd)*10^3 + bd

============================================================
>>> RESULT <<<
============================================================
1234567 x 1234567
= 1524155677489

Computed by: 3 workers in parallel
Algorithm: Karatsuba (Divide-and-Conquer)
Time taken: 45 ms
============================================================
```

## Log-uri în Worker consoles

Fiecare worker va afișa execuția recursivă:
```
Worker 1 executing Karatsuba: 1234 × 1234
  Worker 1 split: a=12, b=34, c=12, d=34
    Worker 1 executing Karatsuba: 12 × 12
      Worker 1 → Base case result: 144
    Worker 1 executing Karatsuba: 34 × 34
      Worker 1 → Base case result: 1156
    Worker 1 executing Karatsuba: 46 × 46
      Worker 1 → Base case result: 2116
  Worker 1 → Result: 1522756
```

## Structura proiectului

```
CalculatorDistribuit/
├── src/main/java/com/calculator/
│   ├── common/
│   │   ├── WorkerService.java        ← Interface RMI (Karatsuba)
│   │   └── Operation.java
│   ├── server/
│   │   ├── WorkerServiceImpl.java    ← Implementare Karatsuba recursiv
│   │   └── WorkerApplication.java    ← Bootstrap worker
│   └── client/
│       ├── DistributedClient.java    ← Master coordinator
│       └── ClientApplication.java
│
├── bin/                               ← Compiled classes
├── run-worker1.bat                    ← Start Worker 1 (port 1099)
├── run-worker2.bat                    ← Start Worker 2 (port 1100)
├── run-worker3.bat                    ← Start Worker 3 (port 1101)
├── start-all-workers.bat              ← Start toate workers
└── run-distributed-client.bat         ← Start client
```

## Rezumat Tehnic

✅ **RPC**: Java RMI  
✅ **Algoritm**: Karatsuba O(n^1.585)  
✅ **Distribuit**: 3 workers în paralel  
✅ **Recursiv**: Fiecare worker aplică Karatsuba recursiv  
✅ **Numere mari**: BigInteger (arbitrar de mari)  
✅ **Master-Worker**: Client coordonează, agregează rezultate  

---

**Implementare completă a algoritmului Karatsuba distribuit! 🚀**
