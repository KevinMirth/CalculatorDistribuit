@echo off
echo ====================================
echo Starting Worker 3 on port 1101...
echo ====================================
java -cp bin com.calculator.server.WorkerApplication 3 1101
pause
