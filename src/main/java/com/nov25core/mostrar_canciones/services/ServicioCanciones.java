package com.nov25core.mostrar_canciones.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nov25core.mostrar_canciones.models.Cancion;
import com.nov25core.mostrar_canciones.repositories.RepositorioCanciones;

@Service
public class ServicioCanciones {
    
    @Autowired
    private RepositorioCanciones repositorioCanciones;

    //Devuelve lista de canciones
    public List<Cancion> obtenerTodasLasCanciones(){
        return repositorioCanciones.findAll();
    }

    //Devuelve cancion por ID
    public Cancion obtenerCancionPorId(Long id){
        return repositorioCanciones.findById(id).orElse(null);
    }

    //Agregar canción
    public Cancion agregarCancion(Cancion cancion) {
        return repositorioCanciones.save(cancion);
    }

}
