@echo off
echo ====================================
echo Starting Worker 2 on port 1100...
echo ====================================
java -cp bin com.calculator.server.WorkerApplication 2 1100
pause
