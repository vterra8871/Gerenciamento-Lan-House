package pkgLanHouse;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.time.Duration;

public class Sessao {
	
	private LocalDateTime horaInicio;
	private LocalDateTime horaFim;
	private Equipamento equipamento;
	private Cliente cliente;
	private ArrayList<ItemConsumo> listaItens = new ArrayList<ItemConsumo>();
	
	public Sessao(Cliente cliente, Equipamento equipamento) {
		super();
		this.equipamento = equipamento;
		this.cliente = cliente;
		
	}
	
	public void registrarInicio() {
		horaInicio = LocalDateTime.now();
	}
	
	public void registrarFim() {
		horaFim = LocalDateTime.now();
	}

	public double calcularTotal() {
	    Duration duracao = Duration.between(this.horaInicio, this.horaFim);
	    double custoEquipamento = equipamento.calcularValorUso(duracao);
	    
	    double custoItens = 0;
	    for (ItemConsumo item : listaItens) {
	    	custoItens = item.getValor() + custoItens;
	    }
	    
	    double subtotal = custoEquipamento + custoItens;
	    double desconto = cliente.calcularDesconto(subtotal);
	    
        double valorTotal = subtotal - desconto;
        return valorTotal;
}

	public void adicionarItem(ItemConsumo item) {
		this.listaItens.add(item);
    }

	public LocalDateTime getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(LocalDateTime horaInicio) {
		this.horaInicio = horaInicio;
	}

	public LocalDateTime getHoraFim() {
		return horaFim;
	}

	public void setHoraFim(LocalDateTime horaFim) {
		this.horaFim = horaFim;
	}

	public Equipamento getEquipamento() {
		return equipamento;
	}

	public void setEquipamento(Equipamento equipamento) {
		this.equipamento = equipamento;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public ArrayList<ItemConsumo> getListaItens() {
		return listaItens;
	}

	public void setListaItens(ArrayList<ItemConsumo> listaItens) {
		this.listaItens = listaItens;
	}

	@Override
	public String toString() {
		return "Sessao [horaInicio=" + horaInicio + ", horaFim=" + horaFim + ", equipamento=" + equipamento
				+ ", cliente=" + cliente + ", listaItens=" + listaItens + "]";
	}

	

	

	
	
	
}