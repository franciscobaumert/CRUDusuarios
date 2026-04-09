package com.tuempresa.crudusuarios.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/external")
public class UsuarioController {

    @GetMapping("/usuarios-random")
    public Object getUsuariosRandom() {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://randomuser.me/api/?results=10";
        return restTemplate.getForObject(url, Object.class);
    }
}