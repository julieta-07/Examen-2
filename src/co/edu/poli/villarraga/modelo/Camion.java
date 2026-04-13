package co.edu.poli.villarraga.modelo;

public class Camion extends MediosTransporte implements TransporteTerrestre {

    // ligera, pesada o perecedera
    private String mercancia;

    public Camion(String id, String marca, String modelo, int capacidadCarga, Encargado encargado, String mercancia) {
        super(id, marca, modelo, capacidadCarga, encargado);
        this.mercancia = mercancia;
    }

    public Camion(String id) {
        super(id, "", "", 0, null);
        this.mercancia = "";
    }

    public String getMercancia() {
        return mercancia;
    }

    public void setMercancia(String mercancia) {
        this.mercancia = mercancia;
    }

    @Override
    public String obtenerPermisos() {
        return "Permiso de circulacion en carretera para camion con mercancia: " + mercancia
                + ". Encargado: " + getEncargado().getNombre()
                + " - Licencia: " + getEncargado().getLicencia();
    }

    @Override
    public double calcularCostoFletes() {
        double tarifa;
        switch (mercancia.toLowerCase()) {
            case "pesada":
                tarifa = 1.5;
                break;
            case "perecedera":
                tarifa = 1.3;
                break;
            default:
                tarifa = 1.0;
                break;
        }
        return getCapacidadCarga() * tarifa * 1000;
    }

    @Override
    public String toString() {
        return "Camion{" +
                "id='" + getId() + '\'' +
                ", marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", capacidadCarga=" + getCapacidadCarga() +
                ", mercancia='" + mercancia + '\'' +
                ", encargado=" + getEncargado() +
                '}';
    }
}