package com.alura.conversorDeMonedas.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
// Se crea una clase para conectar la API.
public class conexionApi {
    private static final String API_KEY = "e0c559689d1d07c53b819b63";
// Metodo que devuelve la tasa de cambio entre dos monedas.
    public static double getTasaDeCambio(String monedaBase, String monedaFinal){
        // Construcción de la URL.
        String url = "https://v6.exchangerate-api.com/v6/"+API_KEY+"/pair/"+ monedaBase +"/"+monedaFinal;

        try{
            //Se crea el cliente
            HttpClient client = HttpClient.newHttpClient();
            // Se crea la solicitud HTTP tipo GET usando la URL previamente construida
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            // Se envia la solicitud y se guarda la respuesta como un String.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            //Convertir el JSON de la respuesta a un objeto JsonObject usando Gson

            JsonObject jsonResponse = new Gson().fromJson(response.body(), JsonObject.class);

            // Obtenemos el valor numero de concersion_rate.

            return jsonResponse.get("conversion_rate").getAsDouble();
        } catch (Exception e) {
            // Registrar si se produce un error lo mostramos por consola y lanzamos una excepcion
            System.err.println("Error al obtener la tasa de cambio: " + e.getMessage());
            throw new RuntimeException("Error al obtener la tasa de cambio.");
        }

    }
}
