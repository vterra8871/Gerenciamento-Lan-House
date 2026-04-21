package pkgLanHouse;

import java.time.Duration;

public abstract class Equipamento {
    private String id;
    private double precoPorHora;
    private boolean estaOcupado = false;

    public Equipamento(String id, double precoPorHora) {
    	super();
        this.id = id;
        this.precoPorHora = precoPorHora;
    }
    
    public abstract double calcularValorUso(Duration duracao);
	
	public boolean ocupar() {
		if (!estaOcupado) {
            estaOcupado = true;
            return true;
        }
		return false;
	}
	
	public boolean liberar() {
		if (estaOcupado) {
	        estaOcupado = false;
	        return true;
	}
		return false;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public double getPrecoPorHora() {
		return precoPorHora;
	}
	public void setPrecoPorHora(double precoPorHora) {
		this.precoPorHora = precoPorHora;
	}
	public boolean isEstaOcupado() {
		return estaOcupado;
	}
	public void setEstaOcupado(boolean estaOcupado) {
		this.estaOcupado = estaOcupado;
	}
	@Override
	public String toString() {
		return "Equipamento [id=" + id + ", precoPorHora=" + precoPorHora + ", estaOcupado=" + estaOcupado + "]";
	}
	
	

}
