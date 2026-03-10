package com.aluracursos.foro.security;

import com.aluracursos.foro.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String secret;

    public String generarToken(Usuario usuario){
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);

            return JWT.create()
                    .withIssuer("ForoHub")
                    .withSubject(usuario.getLogin())
                    .withExpiresAt(fechaExpiracion())
                    .sign(algorithm);

        } catch(JWTCreationException exception){
            throw new RuntimeException("Error generando el Token JWT", exception);
        }
    }

    // 👇 ESTE MÉTODO ES EL QUE FALTABA
    public String getSubject(String token){
        if(token == null){
            throw new RuntimeException("Token nulo o inválido");
        }

        return JWT.require(Algorithm.HMAC256(secret))
                .withIssuer("ForoHub")
                .build()
                .verify(token)
                .getSubject();
    }

    private Instant fechaExpiracion(){
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-05:00"));
    }
}