package pkgLanHouse;
import java.time.Duration;

public class Console extends Equipamento{

	public Console(String id, double precoPorHora) {
		super(id, precoPorHora);
	}
	
	public double calcularValorUso(Duration duracao) {
		double horas = duracao.toMinutes() / 60.0;
        return (horas * getPrecoPorHora()) + 1.00;
	}

}
