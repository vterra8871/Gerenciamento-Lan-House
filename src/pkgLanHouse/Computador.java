package pkgLanHouse;
import java.time.Duration;

public class Computador extends Equipamento{

	public Computador(String id, double precoPorHora) {
		super(id, precoPorHora);
	}
	
	public double calcularValorUso(Duration duracao) {
        double horas = duracao.toMinutes() / 60.0;
        return horas * getPrecoPorHora();
    }

}
