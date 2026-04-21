package pkgLanHouse;

public abstract class Cliente implements Comparable<Cliente>{

	private String nome;
	private String id;
	
	public Cliente(String nome, String id) {
		super();
		this.nome = nome;
		this.id = id;
	}
	
	public int compareTo(Cliente outro) {
        return this.nome.compareTo(outro.getNome());
    }
	
	public abstract double calcularDesconto(double valorTotal);
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "Cliente [nome=" + nome + ", id=" + id + "]";
	}
	
	
	

}
