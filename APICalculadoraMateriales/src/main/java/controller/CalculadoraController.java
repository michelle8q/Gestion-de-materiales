/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dto.RespuestaCalculoDTO;
import dto.SolicitudCalculoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.CalculadoraService;

/**
 *
 * @author ACER
 */
@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<RespuestaCalculoDTO> calcularMateriales(
            @RequestBody SolicitudCalculoDTO solicitud) {

        RespuestaCalculoDTO respuesta =
                calculadoraService.calcularMateriales(solicitud);

        return ResponseEntity.ok(respuesta);
    }
}
