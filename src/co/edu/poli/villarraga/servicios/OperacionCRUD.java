package co.edu.poli.villarraga.servicios;
import co.edu.poli.villarraga.modelo.MediosTransporte;

public interface OperacionCRUD {

    String crear(MediosTransporte medioTransporte);
    MediosTransporte leeruno(String id);
    MediosTransporte[] leertodos();
    String modificar(String id, MediosTransporte M);
    MediosTransporte eliminar(String id);
}