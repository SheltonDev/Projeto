package com.AppRH.AppRH.repository;
import com.AppRH.AppRH.model.usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<usuario, String>{
    usuario findByNomeUsuario(String nomeUsuario);
}
