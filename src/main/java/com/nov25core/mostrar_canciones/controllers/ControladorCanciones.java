package com.nov25core.mostrar_canciones.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.nov25core.mostrar_canciones.models.Cancion;
import com.nov25core.mostrar_canciones.services.ServicioCanciones;

@Controller
public class ControladorCanciones {
    @Autowired
    private ServicioCanciones servicioCanciones;

    // Despliega todas las canciones
    @GetMapping("/canciones")
    public String desplegarCanciones(Model model) {
        model.addAttribute("listaCanciones", servicioCanciones.obtenerTodasLasCanciones());
        return "canciones.jsp"; 
    }

    // Despliega detalle de una canción por id
    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable("idCancion") Long idCancion, Model model) {
        Cancion cancion = servicioCanciones.obtenerCancionPorId(idCancion);
        model.addAttribute("cancion", cancion);
        return "detalleCancion.jsp"; 
    }


}
