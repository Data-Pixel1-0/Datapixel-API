package com.sena.datapixel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DatapixelApplication {

    public static void main(String[] args) {
        SpringApplication.run(DatapixelApplication.class, args);
        System.out.println("----------------------------------------------");
        System.out.println("   API DE DATA PIXEL INICIADA CORRECTAMENTE   ");
        System.out.println("   LISTA PARA RECIBIR DATOS DEL ROBOT         ");
        System.out.println("----------------------------------------------");
    }

}