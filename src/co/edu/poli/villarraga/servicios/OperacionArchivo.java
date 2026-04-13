package co.edu.poli.villarraga.servicios;
import co.edu.poli.villarraga.modelo.MediosTransporte;

public interface OperacionArchivo {

    String serializar();
    MediosTransporte[] deserializar();
}
