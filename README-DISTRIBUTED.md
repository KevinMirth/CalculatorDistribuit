# Calculator Distribuit - Sistem cu Multiple Servere

## 🌐 Arhitectura Sistemului Distribuit

```
                    CLIENT
                      |
        +-------------+-------------+
        |             |             |
    WORKER 1      WORKER 2      WORKER 3
   (Port 1099)   (Port 1100)   (Port 1101)
        |             |             |
    Calculeaza    Calculeaza    Calculeaza
    partea 1/3    partea 2/3    partea 3/3
        |             |             |
        +-------------+-------------+
                      |
                REZULTAT FINAL
```

## 🚀 Cum să Rulezi Sistemul Distribuit

### Pasul 1: Compilare
```bash
compile.bat
```

### Pasul 2: Pornește TOȚI cei 3 Workers

**OPȚIUNE A - Automat (Recomandat):**
```bash
start-all-workers.bat
```
Acest script va deschide 3 ferestre separate, câte una pentru fiecare worker.

**OPȚIUNE B - Manual:**

În 3 terminale separate:
```bash
# Terminal 1
run-worker1.bat

# Terminal 2  
run-worker2.bat

# Terminal 3
run-worker3.bat
```

Vei vedea:
```
=================================================
  Worker 1 is now running
  Port: 1099
  Service: WorkerService1
  Press Enter to stop the worker
=================================================
```

### Pasul 3: Pornește Clientul Distribuit

Într-un terminal nou:
```bash
run-distributed-client.bat
```

## 💻 Exemplu de Utilizare

```
================================================
     DISTRIBUTED CALCULATOR CLIENT
     Using 3 Parallel Workers
================================================

------------------------------------------------
  OPERATIONS:
------------------------------------------------
  1. Distributed Multiplication (uses all workers)
  2. Addition
  3. Subtraction
  4. Division
  0. Exit
------------------------------------------------

> Choose operation: 1

> Enter first number: 1000000
> Enter second number: 500000

>>> Starting DISTRIBUTED MULTIPLICATION <<<
>>> Distributing work to 3 workers...
>>> Sending task to Worker 1...
>>> Sending task to Worker 2...
>>> Sending task to Worker 3...
>>> Received partial result from Worker 1: 166666666666.666666
>>> Received partial result from Worker 2: 166666666666.666666
>>> Received partial result from Worker 3: 166666666666.666666

>>> Aggregating results from all workers...
================================================
  1000000.0000 * 500000.0000 = 500000000000.000000
  Computed by: 3 workers in parallel
  Time taken: 1523 ms
================================================
```

## 🔍 Ce Se Întâmplă în Spatele Scenei

### 1. Distribuirea Calculului
Când înmulțești 2 numere mari, clientul:
- Împarte calculul în 3 părți
- Trimite fiecare parte către un worker diferit **în paralel**
- Fiecare worker calculează partea sa **simultan**

### 2. Comunicarea RPC
- Worker 1 (port 1099) primește sarcina și calculează
- Worker 2 (port 1100) primește sarcina și calculează  
- Worker 3 (port 1101) primește sarcina și calculează
- **Toate lucrează în același timp!**

### 3. Agregarea Rezultatelor
- Clientul așteaptă răspunsurile de la toți workers
- Agregă rezultatele parțiale
- Afișează rezultatul final

## 📊 Monitorizarea Workers

În fiecare fereastră de worker vei vedea:
```
Worker 1 executing partial multiply
  Input: a=1000000.0, b=500000.0
  Worker 1 computed: first third = 166666666666.666666
  Worker 1 result: 166666666666.666666
```

## 🎯 Avantajele Sistemului Distribuit

✅ **Calcul Paralel**: Cei 3 workers lucrează simultan  
✅ **Scalabilitate**: Poți adăuga mai mulți workers  
✅ **Toleranță la Erori**: Dacă un worker cade, alții continuă  
✅ **Distributed Computing Real**: Fiecare worker e un proces separat  

## 🛠️ Fișierele Proiectului

### Servere (Workers)
- `WorkerService.java` - Interfața RPC pentru workers
- `WorkerServiceImpl.java` - Implementarea calculelor parțiale
- `WorkerApplication.java` - Server pentru fiecare worker

### Client
- `DistributedClient.java` - Client care coordonează workers în paralel

### Scripts
- `start-all-workers.bat` - Pornește toți cei 3 workers automat
- `run-worker1.bat`, `run-worker2.bat`, `run-worker3.bat` - Workers individuali
- `run-distributed-client.bat` - Pornește clientul

## 📝 Note Importante

1. **Trebuie să pornești TOȚI cei 3 workers** înainte de client
2. Fiecare worker rulează pe un **port diferit** (1099, 1100, 1101)
3. Calculul este **distribuit în paralel** - vezi în consola fiecărui worker
4. Poți opri un worker (Press Enter) și sistemul continuă cu workers rămași

## 🎓 Pentru Proiectul Tău

Acest sistem demonstrează:
- ✅ **Calcul distribuit real** cu multiple servere
- ✅ **Procesare paralelă** - workers lucrează simultan  
- ✅ **Comunicare RPC** între client și multiple servere
- ✅ **Agregare de rezultate** de la servere diferite
- ✅ **Arhitectură scalabilă** - poți adăuga oricâți workers

Perfect pentru cerința: "o parte din înmulțire să o facă un server, iar cealaltă parte alt server"! 🚀
