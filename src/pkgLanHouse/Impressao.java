package pkgLanHouse;

public class Impressao extends ItemConsumo{
	
	public Impressao(int quantidade, double precoUnitario) {
		super("Impressão", quantidade, precoUnitario);
	}

	public double getValor() {
		return getQuantidade() * getPrecoUnitario();
	}
	
}
