package pkgLanHouse;

public class Refrigerante extends ItemConsumo{

	public Refrigerante(String descricao, int quantidade, double precoUnitario) {
		super(descricao, quantidade, precoUnitario);
	}

	public double getValor() {
		return getQuantidade() * getPrecoUnitario();
	}


}