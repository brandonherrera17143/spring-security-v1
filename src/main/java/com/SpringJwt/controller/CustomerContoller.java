package com.SpringJwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("api")
@RestController
public class CustomerContoller {

    @Autowired
    private SessionRegistry sessionRegistry;

    @RequestMapping("/ruta-publica")
    public String testPublico(){
        return "Esta es una API publica";
    }

    @GetMapping("/ruta-privada")
    public String testPrivadado(){
        return "esta es una API privada";
    }

    @GetMapping("/ruta-sesion")
    public ResponseEntity<?> detalleSesion(){
        String sesionId = "";
        User userObject = null;

        List<Object> sesiones = sessionRegistry.getAllPrincipals();
        for(Object sesion : sesiones){
            if(sesion instanceof User){
                userObject =(User) sesion;
            }
            List<SessionInformation> sessionInformations = sessionRegistry.getAllSessions(sesion, true);
            for(SessionInformation sesionInfo:sessionInformations){
                sesionId = sesionInfo.getSessionId();
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("response", "sesion creada");
        response.put("sesionId", sesionId);
        response.put("user", userObject);
        return  ResponseEntity.ok(response);
    }
}