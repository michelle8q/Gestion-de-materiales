/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraMateriales;

import dto.RespuestaCalculoPaqueteDTO;
import dto.SolicitudCalculoPaqueteDTO;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 *
 * @author Jorge
 */
public class ClienteAPI {
    private final String urlAPI = "http://localhost:8080/api/calculadora/calcular";

    private final HttpClient clienteHTTP;
    private final ObjectMapper mapper;

    public ClienteAPI() {
        clienteHTTP = HttpClient.newHttpClient();
        mapper = new ObjectMapper();
    }

    public RespuestaCalculoPaqueteDTO calcularMateriales(SolicitudCalculoPaqueteDTO solicitud) {
        try {
            String jsonSolicitud = mapper.writeValueAsString(solicitud);
            
            HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(urlAPI)).timeout(Duration.ofSeconds(15)).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(jsonSolicitud)).build();
            HttpResponse<String> respuesta = clienteHTTP.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() != 200) {
                throw new RuntimeException("Error de la API. Código HTTP: " + respuesta.statusCode() + ". Respuesta: " + respuesta.body());
            }

            return mapper.readValue(respuesta.body(), RespuestaCalculoPaqueteDTO.class);
            
        } catch (IOException e) {
            throw new RuntimeException("No fue posible comunicarse con la API.", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("La comunicación con la API fue interrumpida.", e);
        }
    }
}
