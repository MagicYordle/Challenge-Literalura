package com.Yordle.libreria.model;

import jakarta.persistence.*;

@Entity
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer nacimiento;
    private Integer fallecimiento;

    public Autor() {
    }

    public Autor(DatosAutor datos){
        this.nombre = datos.name();
        this.nacimiento = datos.birth_year();
        this.fallecimiento = datos.death_year();
    }

    public String getName(){
        return nombre;
    }

    public void setName(String nombre){
        this.nombre = nombre;
    }

    public Integer getNacimiento(){
        return nacimiento;
    }

    public void setNacimiento(Integer nacimiento){
        this.nacimiento = nacimiento;
    }

    public Integer getFallecimiento(){
        return fallecimiento;
    }

    public void setFallecimiento(Integer fallecimiento){
        this.fallecimiento = fallecimiento;
    }
    @Override
    public String toString() {
        return "Autor{" +
                "nombre='" + nombre + '\'' +
                ", nacimiento=" + nacimiento +
                ", fallecimiento=" + fallecimiento +
                '}';
    }
}
