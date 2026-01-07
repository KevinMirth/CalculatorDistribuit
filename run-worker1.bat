@echo off
echo ====================================
echo Starting Worker 1 on port 1099...
echo ====================================
java -cp bin com.calculator.server.WorkerApplication 1 1099
pause
