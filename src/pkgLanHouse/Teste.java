package pkgLanHouse;

import java.time.LocalDateTime;

public class Teste {
	
	public static void listarStatusEquipamentos(LanHouse lh, String titulo) {
		System.out.println("   " + titulo);
		for (Equipamento e : lh.getEquipamentos()) {
			String status;
			if (e.isEstaOcupado()) {
			    status = "Ocupado";
			} else {
			    status = "Livre";
			}
			System.out.printf("| %s | R$ %.2f/h | %s\n", e.getId(), e.getPrecoPorHora(), status);
		}
		
	}
	
	public static void main(String[] args) {

	LanHouse GameHouseMonlevade = new LanHouse();
	
	Equipamento pc01 = new Computador("PC-01", 5.00);
	Equipamento ps2 = new Console("PS2-01", 3.00);
	
	GameHouseMonlevade.adicionarEquipamento(pc01);
	GameHouseMonlevade.adicionarEquipamento(ps2);
	
	Cliente clienteVinícius = new ClienteNormal("Vinícius", "C001");
	Cliente clientePedro = new ClienteMestre("Pedro", "C002");
	
	listarStatusEquipamentos(GameHouseMonlevade, "Game House Monlevade");
	
	Sessao sessaoVinicius1 = GameHouseMonlevade.iniciarSessao(clienteVinícius, "PC-01");
	System.out.println("\nSessão iniciada para " + sessaoVinicius1.getCliente().getNome() + " no " + sessaoVinicius1.getEquipamento().getId() + "\n");
	
	listarStatusEquipamentos(GameHouseMonlevade, "Game House Monlevade");
	
	LocalDateTime inicio = sessaoVinicius1.getHoraInicio();
	LocalDateTime inicioSimulado = inicio.minusMinutes(30);
	sessaoVinicius1.setHoraInicio(inicioSimulado);
	System.out.println("\nTempo de uso simulado: 30 minutos (PC = R$ 5.00 / h)");
	GameHouseMonlevade.registrarConsumo(sessaoVinicius1, new Impressao (10, 0.50));
	System.out.println("Páginas Imprimidas: 10 páginas (R$ 0.50 / página)");
	GameHouseMonlevade.registrarConsumo(sessaoVinicius1, new Refrigerante("Coca-Cola", 3, 4.00));
	System.out.println("3 Coca-Cola consumidas (3 * R$ 4.00 = R$ 12.00)");

	
	double totalVinícius = GameHouseMonlevade.finalizarSessao(sessaoVinicius1);
	System.out.println("\nTotal a Pagar (Sem desconto): R$ " + String.format("%.2f", totalVinícius) + "\n");
	
	listarStatusEquipamentos(GameHouseMonlevade, "Game House Monlevade");
	
	Sessao sessaoPedro1 = GameHouseMonlevade.iniciarSessao(clientePedro, "PS2-01");
	System.out.println("\nSessão iniciada para " + sessaoPedro1.getCliente().getNome() + " no " + sessaoPedro1.getEquipamento().getId() + "\n");
	
	listarStatusEquipamentos(GameHouseMonlevade, "Game House Monlevade");

	
	LocalDateTime inicio1 = sessaoPedro1.getHoraInicio();
	LocalDateTime inicioSimulado1 = inicio1.minusMinutes(30);
	sessaoPedro1.setHoraInicio(inicioSimulado1);
	System.out.println("\nTempo de uso simulado: 30 minutos (PS2 = R$ 3.00 / h)");

	double totalPedro = GameHouseMonlevade.finalizarSessao(sessaoPedro1);
	System.out.println("\nTotal a Pagar (Com desconto Mestre e taxa Controle): R$ " + String.format("%.2f", totalPedro) + "\n") ;
	
    Cliente clienteMario = new ClienteNormal("Mario", "C003");
    Cliente clienteArthur = new ClienteMestre("Arthur", "C004");
    Cliente clienteAldair = new ClienteNormal("Aldair", "C005");
	
    GameHouseMonlevade.adicionarCliente(clienteVinícius);
    GameHouseMonlevade.adicionarCliente(clientePedro);
    GameHouseMonlevade.adicionarCliente(clienteMario);
    GameHouseMonlevade.adicionarCliente(clienteArthur);
    GameHouseMonlevade.adicionarCliente(clienteAldair);
    
    GameHouseMonlevade.listarClientesOrdenados();
	
	}

}
