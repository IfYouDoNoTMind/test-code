@echo off
echo Установка переменных окружения (замените на свои):
set EVERNOTE_EMAIL=ваш_email@example.com
set EVERNOTE_PASSWORD=ваш_пароль

echo.
echo Компиляция проекта...
javac -cp ".;*" *.java

echo.
echo Запуск тестов...
java -cp ".;*" LoginTest

pause