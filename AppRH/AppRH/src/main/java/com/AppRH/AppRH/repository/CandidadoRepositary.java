package com.AppRH.AppRH.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.AppRH.AppRH.model.Candidato;
import com.AppRH.AppRH.model.Vaga;

public interface CandidadoRepositary extends CrudRepository <Candidato, String> {
    
    //Encontrar o Candidato pelo nome e Codigo
    Iterable <Candidato>findByVaga(Vaga vaga);

    Candidato findById(long id);

    Candidato findByBi(String bi);

    List<Candidato>findByCandidato(String nome);
}
