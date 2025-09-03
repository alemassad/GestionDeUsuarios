package com.primeraApi.primeraApi.dao;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.primeraApi.primeraApi.models.Usuario;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import jakarta.persistence.EntityManager;

@Repository
@Transactional
public class UsuarioDaoImp implements UsuarioDao {

    @jakarta.persistence.PersistenceContext
    EntityManager entityManager;

    @Override
    @Transactional
    public List<Usuario> getAllUsuarios() {
        String query = "FROM Usuario";
        return entityManager.createQuery(query, Usuario.class).getResultList();
        }
    
    
    @Override
    @Transactional
    public void deleteUsuario(Long id) {
        Usuario usuario = entityManager.find(Usuario.class, id);
        if (usuario != null) {
            entityManager.remove(usuario);
        }
    }

    @Override
    @Transactional
    public void registrar(Usuario usuario) {
        entityManager.merge(usuario);
    }

    @Override
    @Transactional
    public Usuario obtenerUsuarioPorCredenciales(Usuario usuario) {
        String query = "FROM Usuario u WHERE u.email = :email";
        List<Usuario> resultados = entityManager.createQuery(query, Usuario.class)
                .setParameter("email", usuario.getEmail())
                .getResultList();

        if (resultados.isEmpty()) {
            return null;
        } 
        String passwordHashed = resultados.get(0).getPassword();
        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        char[] passwordChars = usuario.getPassword().toCharArray();
        try {
            if (argon2.verify(passwordHashed, passwordChars)) {
                return resultados.get(0);
            }
            return null;
        } finally {
            argon2.wipeArray(passwordChars);
        }
    }
}