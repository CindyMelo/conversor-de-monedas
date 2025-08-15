package com.alura.conversorDeMonedas.conversor;
import com.alura.conversorDeMonedas.api.conexionApi;

public class ConversorMonedas {
    public static void convertir(String monedaBase, String monedaFinal, double monto){

        double tasa = conexionApi.getTasaDeCambio(monedaBase, monedaFinal);
        double resultado = monto * tasa;
        System.out.println(monto + " " + monedaBase + " equivalen a " + resultado + " " + monedaFinal);

    }
}
