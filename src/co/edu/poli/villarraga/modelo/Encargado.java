package co.edu.poli.villarraga.modelo;

import java.io.Serializable;

public class Encargado implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String nombre;
    private String licencia;

    public Encargado(String id, String nombre, String licencia) {
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    @Override
    public String toString() {
        return "Encargado{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", licencia='" + licencia + '\'' +
                '}';
    }
}