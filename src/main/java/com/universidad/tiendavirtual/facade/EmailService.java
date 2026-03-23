package com.universidad.tiendavirtual.facade;

import org.springframework.stereotype.Component;
@Component
public class EmailService {
    public void enviar(String dest, String asunto, String cuerpo) {
        System.out.println("EMAIL → " + dest + " | " + asunto);
    }
}

