package pkgLanHouse;

public abstract class ItemConsumo {
	private String descricao;
	private int quantidade;
    private double precoUnitario;

	public ItemConsumo(String descricao, int quantidade, double precoUnitario) {
		super();
		this.descricao = descricao;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
	}
	
	public abstract double getValor();

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getPrecoUnitario() {
		return precoUnitario;
	}

	public void setPrecoUnitario(double precoUnitario) {
		this.precoUnitario = precoUnitario;
	}

	@Override
	public String toString() {
		return "ItemConsumo [descricao=" + descricao + ", quantidade=" + quantidade + ", precoUnitario=" + precoUnitario
				+ "]";
	}


}
