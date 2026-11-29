package com.AppRH.AppRH.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import com.AppRH.AppRH.model.Vaga;

public interface VagaRepositary extends CrudRepository<Vaga, String>{
    Vaga findByCodigo(long codigo);
    Vaga findByName(String name);
}
