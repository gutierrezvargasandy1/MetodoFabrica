@echo off
setlocal enabledelayedexpansion

echo Creando estructura del Juego de Fantasia...

:: Crear carpeta principal
mkdir "JuegoDeFantacia" 2>nul
cd "JuegoDeFantacia"

:: Crear estructura de directorios
mkdir src 2>nul
cd src
mkdir modelo 2>nul

:: Crear archivos Java en src/modelo/
echo Creando archivos Java...

:: Personaje.java
echo package modelo;> modelo/Personaje.java
echo.>> modelo/Personaje.java
echo public abstract class Personaje {>> modelo/Personaje.java
echo }>> modelo/Personaje.java

:: Guerrero.java (PACKAGE-PRIVATE)
echo package modelo;> modelo/Guerrero.java
echo.>> modelo/Guerrero.java
echo class Guerrero extends Personaje {>> modelo/Guerrero.java
echo }>> modelo/Guerrero.java

:: Mago.java (PACKAGE-PRIVATE)
echo package modelo;> modelo/Mago.java
echo.>> modelo/Mago.java
echo class Mago extends Personaje {>> modelo/Mago.java
echo }>> modelo/Mago.java

:: Arquero.java (PACKAGE-PRIVATE)
echo package modelo;> modelo/Arquero.java
echo.>> modelo/Arquero.java
echo class Arquero extends Personaje {>> modelo/Arquero.java
echo }>> modelo/Arquero.java

:: PersonajeFactory.java
echo package modelo;> modelo/PersonajeFactory.java
echo.>> modelo/PersonajeFactory.java
echo public class PersonajeFactory {>> modelo/PersonajeFactory.java
echo }>> modelo/PersonajeFactory.java

:: Main.java (en la carpeta src) - CORREGIDO
echo import modelo.*;> Main.java
echo.>> Main.java
echo public class Main {>> Main.java
echo     public static void main(String[] args) {>> Main.java
echo     }>> Main.java
echo }>> Main.java

echo.
echo Estructura creada exitosamente!
echo.
echo Directorio creado:
echo JuegoDeFantacia/
echo ├── src/
echo │   ├── modelo/
echo │   │   ├── Personaje.java
echo │   │   ├── Guerrero.java
echo │   │   ├── Mago.java
echo │   │   ├── Arquero.java
echo │   │   └── PersonajeFactory.java
echo │   └── Main.java

dir /b /s
pause