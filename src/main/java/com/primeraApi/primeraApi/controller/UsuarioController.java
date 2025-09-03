package com.primeraApi.primeraApi.controller;

import org.springframework.web.bind.annotation.RestController;
import com.primeraApi.primeraApi.dao.UsuarioDao;
import com.primeraApi.primeraApi.models.Usuario;
import com.primeraApi.primeraApi.utils.JWTUtil;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class UsuarioController {

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private UsuarioDao usuarioDao;

    private boolean validarToken(String token) {
        String usuarioId = jwtUtil.getId(token);
        return usuarioId != null;
    }

    @GetMapping("usuario/{id}")
    public Usuario getUsuario(@PathVariable Long id) {

        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNombre("Juan");
        usuario.setEmail("juan@example.com");
        usuario.setPassword("password123");
        usuario.setTelefono("123456789");
        return usuario;
    }

    @GetMapping("usuarios")
    public List<Usuario> getAllUsuarios(@RequestHeader("Authorization") String token) {

       if (!validarToken(token)) {
           return null;
       }

        return usuarioDao.getAllUsuarios();
    }

    @DeleteMapping("usuario/{id}")
    public void deleteUsuario(@RequestHeader("Authorization") String token,@PathVariable Long id) {

       if (!validarToken(token)) {
           return;
       }

       usuarioDao.deleteUsuario(id);
    }

    @PostMapping("usuarios")
    public void registrarUsuarios(@RequestBody Usuario usuario) {

        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        char[] passwordChars = usuario.getPassword().toCharArray();
        String hash = argon2.hash(1, 1024, 1, passwordChars);
        usuario.setPassword(hash);
        usuarioDao.registrar(usuario);
    }

    


}
