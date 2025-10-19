package es.daw.dada.model;

import java.math.BigInteger;

public class Autor {

    private Long id;
    private String name;

    public Autor(Long id, String nombre) {
        this.id = id;
        this.name = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return name;
    }

    public void setNombre(String nombre) {
        this.name = nombre;
    }
}
