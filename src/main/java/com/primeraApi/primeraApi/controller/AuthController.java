package com.primeraApi.primeraApi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.primeraApi.primeraApi.dao.UsuarioDao;
import com.primeraApi.primeraApi.models.Usuario;
import com.primeraApi.primeraApi.utils.JWTUtil;

@RestController
public class AuthController {

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {

        Usuario usuarioLogueado = usuarioDao.obtenerUsuarioPorCredenciales(usuario);
       if(usuarioLogueado != null) {
           String token = jwtUtil.create(usuarioLogueado.getId().toString(), usuarioLogueado.getEmail());
           return token;
       } else {
           return "Credenciales inválidas";
       }
    }
}   