package co.edu.poli.villarraga.servicios;

import co.edu.poli.villarraga.modelo.Camion;
import co.edu.poli.villarraga.modelo.MediosTransporte;

import java.io.*;

public class ImplementacionOperacionCRUD implements OperacionCRUD, OperacionArchivo {

    private MediosTransporte[] arregloMedioTransporte;
    private static final String NOMBRE_ARCHIVO = "medios_transporte.dat";

    public ImplementacionOperacionCRUD() {
        this.arregloMedioTransporte = new MediosTransporte[3];
    }

    public MediosTransporte[] getArregloMedioTransporte() {
        return arregloMedioTransporte;
    }

    public void setArregloMedioTransporte(MediosTransporte[] arregloMedioTransporte) {
        this.arregloMedioTransporte = arregloMedioTransporte;
    }

    @Override
    public String crear(MediosTransporte medioTransporte) {
        for (int i = 0; i < arregloMedioTransporte.length; i++) {
            if (arregloMedioTransporte[i] == null) {
                arregloMedioTransporte[i] = medioTransporte;
                return "Medio de transporte creado en la posicion " + i;
            }
        }
        return "No hay espacio disponible. El arreglo esta lleno (maximo 3 registros).";
    }

    @Override
    public MediosTransporte leeruno(String id) {
        for (MediosTransporte m : arregloMedioTransporte) {
            if (m != null && m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public MediosTransporte[] leertodos() {
        return arregloMedioTransporte;
    }

    @Override
    public String modificar(String id, MediosTransporte M) {
        for (int i = 0; i < arregloMedioTransporte.length; i++) {
            if (arregloMedioTransporte[i] != null && arregloMedioTransporte[i].getId().equalsIgnoreCase(id)) {
                arregloMedioTransporte[i] = M;
                return "Medio de transporte con ID '" + id + "' modificado correctamente.";
            }
        }
        return "No se encontro un medio de transporte con ID: " + id;
    }

    @Override
    public MediosTransporte eliminar(String id) {
        for (int i = 0; i < arregloMedioTransporte.length; i++) {
            if (arregloMedioTransporte[i] != null && arregloMedioTransporte[i].getId().equalsIgnoreCase(id)) {
                MediosTransporte eliminado = arregloMedioTransporte[i];
                arregloMedioTransporte[i] = null;
                return eliminado;
            }
        }
        return null;
    }

    @Override
    public String serializar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_ARCHIVO))) {
            oos.writeObject(arregloMedioTransporte);
            return "Datos guardados correctamente en el archivo: " + NOMBRE_ARCHIVO;
        } catch (IOException e) {
            return "Error al guardar: " + e.getMessage();
        }
    }

    @Override
    public MediosTransporte[] deserializar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOMBRE_ARCHIVO))) {
            arregloMedioTransporte = (MediosTransporte[]) ois.readObject();
            return arregloMedioTransporte;
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ImplementacionOperacionCRUD{\n");
        for (int i = 0; i < arregloMedioTransporte.length; i++) {
            sb.append("  [").append(i).append("]: ");
            sb.append(arregloMedioTransporte[i] != null ? arregloMedioTransporte[i].toString() : "null");
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}