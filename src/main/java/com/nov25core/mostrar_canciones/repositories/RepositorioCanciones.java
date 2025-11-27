package com.nov25core.mostrar_canciones.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nov25core.mostrar_canciones.models.Cancion;

@Repository
public interface RepositorioCanciones extends CrudRepository<Cancion, Long>{

    // Devuelve todas las canciones como lista
    List<Cancion> findAll();

} 
