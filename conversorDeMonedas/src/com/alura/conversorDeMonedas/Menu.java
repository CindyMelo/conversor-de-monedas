package com.alura.conversorDeMonedas;

import com.alura.conversorDeMonedas.conversor.ConversorMonedas;

import java.util.Scanner;

public class Menu {
    Scanner teclado = new Scanner(System.in);

    // hay que crear una llamada a la otra clase, pero aun no esta esa clase.
    int opcion = 0;

    void mostrar() {


        // Creamos un while, dentro de el el usuario debe ingresar la opción.
        while (true) {
            System.out.println("Ingrese la opción correspondiente:\n" +
                    "1. Dolar a peso argentino\n" +
                    "2. Peso argentino a dolar\n" +
                    "3. Dolar a real brasilero\n" +
                    "4. Real brasilero a dolar\n" +
                    "5. Dolar a peso colombiano\n" +
                    "6. Peso colombiano a dolar\n" +
                    "7. Salir\n" +
                    ":");
            opcion = teclado.nextInt();
            System.out.println("Su opción elegida fue el número: " + opcion + "\n");
            //Si la opción elegida por el usuario es 7 el programa se termina
            if (opcion == 7) {
                System.out.println("Finalizo el programa");
                break;
            }
            if (opcion < 1 || opcion > 7) {
                System.out.println("Opción inválida. Intente nuevamente.\n");
                continue; // Volver al inicio del bucle para mostrar el menú nuevamente
            }
            // El usuario ingresa el monto a convertir.

            System.out.println("Ingrese el monto a convertir:");
            double monto = teclado.nextDouble();
            switch (opcion) {
                case 1:
                    ConversorMonedas.convertir("USD", "ARS", monto);
                    break;
                case 2:
                    ConversorMonedas.convertir("ARS", "USD", monto);
                    break;
                case 3:
                    ConversorMonedas.convertir("USD", "BRL", monto);
                    break;
                case 4:
                    ConversorMonedas.convertir("BRL", "USD", monto);
                    break;
                case 5:
                    ConversorMonedas.convertir("USD", "COP", monto);
                    break;
                case 6:
                    ConversorMonedas.convertir("COP", "USD", monto);
                    break;
               // default:
                    //System.out.println("Opción inválida. Intente nuevamente.");

            }

        }
    }
}

