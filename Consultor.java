package sem2.aula0810;

public class Consultor extends Funcionario {

	public Consultor(int id, String nome, String telefone, int matricula, String endereco) {

		super(id, nome, telefone, matricula, endereco);

	}

	@Override
	public double calcularSalario(double salarioContrato, double desconto) {
		return salarioContrato - desconto;
	}

}
