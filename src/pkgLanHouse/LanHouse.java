package pkgLanHouse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LanHouse {

	private List<Equipamento> equipamentos = new ArrayList<>();
	private List<Sessao> sessoes = new ArrayList<>();
	private List<Cliente> clientes = new ArrayList<>();
	
	public LanHouse() {
		super();
	}
	
	public void adicionarCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }
	
	public void listarClientesOrdenados() {
        Collections.sort(clientes); 
        System.out.println("Lista de Clientes em Ordem Alfabética");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }


	public void adicionarEquipamento(Equipamento equipamento) {
        equipamentos.add(equipamento);
	}
	
	
	private Equipamento buscarEquipamento(String idEquipamento) {
	    for (Equipamento e : equipamentos) {
	        if (e.getId().equals(idEquipamento)) {
	            return e;
	        }
	    }
	    return null;
	}

	public Sessao iniciarSessao(Cliente cliente, String idEquipamento) {
		Equipamento equipamento = buscarEquipamento(idEquipamento);
		if (equipamento != null && equipamento.ocupar()) {
		Sessao novaSessao = new Sessao(cliente, equipamento);
		novaSessao.registrarInicio();
		sessoes.add(novaSessao);
		return novaSessao;
	}
		return null;
	}
	
	
	
	public double finalizarSessao(Sessao sessao) {
		sessao.registrarFim();
		double total = sessao.calcularTotal();
		sessao.getEquipamento().liberar();
		return total;
	}
	
	
	public void registrarConsumo(Sessao sessao, ItemConsumo item) {
		sessao.adicionarItem(item);
    }


	public List<Equipamento> getEquipamentos() {
		return equipamentos;
	}


	public void setEquipamentos(List<Equipamento> equipamentos) {
		this.equipamentos = equipamentos;
	}


	public List<Sessao> getSessoes() {
		return sessoes;
	}


	public void setSessoes(List<Sessao> sessoes) {
		this.sessoes = sessoes;
	}


	@Override
	public String toString() {
		return "LanHouse [equipamentos=" + equipamentos + ", sessoes=" + sessoes + "]";
	}
	

	
	
}
