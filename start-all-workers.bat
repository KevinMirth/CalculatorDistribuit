@echo off
echo ====================================================
echo Starting ALL 3 Workers in separate windows...
echo ====================================================

start "Worker 1 - Port 1099" cmd /k "cd /d "%CD%" && java -cp bin com.calculator.server.WorkerApplication 1 1099"
timeout /t 2 /nobreak >nul

start "Worker 2 - Port 1100" cmd /k "cd /d "%CD%" && java -cp bin com.calculator.server.WorkerApplication 2 1100"
timeout /t 2 /nobreak >nul

start "Worker 3 - Port 1101" cmd /k "cd /d "%CD%" && java -cp bin com.calculator.server.WorkerApplication 3 1101"

echo.
echo ====================================================
echo All 3 workers started in separate windows!
echo Now you can run the distributed client.
echo ====================================================
pause
