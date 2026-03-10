package com.aluracursos.foro.controller;

import com.aluracursos.foro.model.Usuario;
import com.aluracursos.foro.model.dto.DatosAutenticacion;
import com.aluracursos.foro.model.dto.DatosJWTToken;
import com.aluracursos.foro.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity autenticar(@RequestBody DatosAutenticacion datos) {

        var authenticationToken =
                new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());

        var autenticacion = authenticationManager.authenticate(authenticationToken);

        var token = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new DatosJWTToken(token));
    }
}


