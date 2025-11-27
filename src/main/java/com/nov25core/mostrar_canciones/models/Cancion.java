package com.nov25core.mostrar_canciones.models;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "canciones")
public class Cancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Size(min = 5, message = "Debe contener al menos 5 caracteres.")
    private String titulo;
    @Size(min = 3, message = "Debe contener al menos 3 caracteres.")
    private String artista;
    @Size(min = 3, message = "Debe contener al menos 3 caracteres.")
    private String album;
    @Size(min = 3, message = "Debe contener al menos 3 caracteres.")
    private String genero;
    @Size(min = 3, message = "Debe contener al menos 3 caracteres.")
    private String idioma;
    @CreationTimestamp
    //solo insertar, no se puede modificar
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDate fechaCreacion;
    //se actualiza la fecha cada vez que se actualiza
    @UpdateTimestamp
    @Column(name="fecha_actualizacion")
    private LocalDate fechaActualizacion;

    //Constructor vacio
    public Cancion() {
    }

    //Getters y Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getArtista() {
        return artista;
    }
    public void setArtista(String artista) {
        this.artista = artista;
    }
    public String getAlbum() {
        return album;
    }
    public void setAlbum(String album) {
        this.album = album;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public String getIdioma() {
        return idioma;
    }
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public LocalDate getFechaActualizacion() { return fechaActualizacion; }

    @Override
    public String toString() {
        return "cancion [id=" + id + ", titulo=" + titulo + ", artista=" + artista + ", album=" + album + ", genero="
                + genero + ", idioma=" + idioma + ", fechaCreacion=" + fechaCreacion + ", fechaActualizacion="
                + fechaActualizacion + "]";
    }

    
}
