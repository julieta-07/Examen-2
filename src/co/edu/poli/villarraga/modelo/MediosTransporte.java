package co.edu.poli.villarraga.modelo;
import java.io.Serializable;

	public abstract class MediosTransporte implements Serializable {

	    private static final long serialVersionUID = 1L;

	    private String id;
	    private String marca;
	    private String modelo;
	    private int capacidadCarga;
	    private Encargado encargado;

	    public MediosTransporte(String id, String marca, String modelo, int capacidadCarga, Encargado encargado) {
	        this.id = id;
	        this.marca = marca;
	        this.modelo = modelo;
	        this.capacidadCarga = capacidadCarga;
	        this.encargado = encargado;
	    }

	    public String getId() {
	        return id;
	    }

	    public void setId(String id) {
	        this.id = id;
	    }

	    public String getMarca() {
	        return marca;
	    }

	    public void setMarca(String marca) {
	        this.marca = marca;
	    }

	    public String getModelo() {
	        return modelo;
	    }

	    public void setModelo(String modelo) {
	        this.modelo = modelo;
	    }

	    public int getCapacidadCarga() {
	        return capacidadCarga;
	    }

	    public void setCapacidadCarga(int capacidadCarga) {
	        this.capacidadCarga = capacidadCarga;
	    }

	    public Encargado getEncargado() {
	        return encargado;
	    }

	    public void setEncargado(Encargado encargado) {
	        this.encargado = encargado;
	    }

	    @Override
	    public String toString() {
	        return "MediosTransporte{" +
	                "id='" + id + '\'' +
	                ", marca='" + marca + '\'' +
	                ", modelo='" + modelo + '\'' +
	                ", capacidadCarga=" + capacidadCarga +
	                ", encargado=" + encargado +
	                '}';
	    }
	}
