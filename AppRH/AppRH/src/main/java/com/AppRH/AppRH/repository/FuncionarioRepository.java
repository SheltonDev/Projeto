package com.AppRH.AppRH.repository;
import com.AppRH.AppRH.model.Funcionario;

import org.springframework.data.repository.CrudRepository;

public interface FuncionarioRepository extends CrudRepository<Funcionario, String>{
    Funcionario findByNome(String nome);
    Funcionario findByBi(String bi);

}
