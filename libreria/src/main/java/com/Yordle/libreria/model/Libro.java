package com.Yordle.libreria.model;

import jakarta.persistence.*;

@Entity
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    @ManyToMany
    private String autor;
    private String idioma;
    private Integer descargas;
    

    public Libro() {}

    public Libro(DatosLibro datos, Autor autor) {
        this.titulo = datos.title();
        this.autor = autor.getName();
        this.idioma = datos.languages().isEmpty() ? "N/A" : datos.languages().get(0);
        this.descargas = datos.download_count();
    }
    

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getDescargas() {
        return descargas;
    }

    public void setDescargas(Integer descargas) {
        this.descargas = descargas;
    }
}
