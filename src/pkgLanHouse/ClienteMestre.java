package pkgLanHouse;

public class ClienteMestre extends Cliente{

	public ClienteMestre(String nome, String id) {
		super(nome, id);
	}
	
	public double calcularDesconto(double valorTotal) {
		return valorTotal * 0.10;
	}


}
