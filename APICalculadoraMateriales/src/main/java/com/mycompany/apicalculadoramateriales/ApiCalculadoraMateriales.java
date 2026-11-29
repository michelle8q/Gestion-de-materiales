/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.apicalculadoramateriales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 *
 * @author ACER
 */
@SpringBootApplication(scanBasePackages = {
    "com.mycompany.apicalculadoramateriales",
    "controller",
    "service"
})
public class ApiCalculadoraMateriales {
    public static void main(String[] args) {
        SpringApplication.run(ApiCalculadoraMateriales.class, args);
    }
}