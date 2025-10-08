package sem2.aula0810;

public class PrincipalFuncioanario {

	public static void main(String[] args) {
		Horista horista = new Horista(01, "lerdao", "9999", 10, "Rua dos lerdao");
		System.out.println("===TABELA DE SALÁRIOS===");
		System.out.println("\n===HORISTA===");
		System.out.println("Nome: " + horista.getNome());
		System.out.println("ID: " + horista.getId());
		System.out.println("Telefone: " + horista.getTelefone());
		System.out.println("Matrícula: " + horista.getMatricula());
		System.out.println("Endereço: " + horista.getEndereco());
		System.out.println("Salário Líquido: " + horista.calcularSalario(100, 1200));

		Jornada jornada = new Jornada(02, "nelson mandela", "9999", 10, "baile do mandela");
		System.out.println("\n===JORNADA===");
		System.out.println("Nome: " + jornada.getNome());
		System.out.println("ID: " + jornada.getId());
		System.out.println("Telefone: " + jornada.getTelefone());
		System.out.println("Matrícula: " + jornada.getMatricula());
		System.out.println("Endereço: " + jornada.getEndereco());
		System.out.println("Salário Líquido: " + jornada.calcularSalario(500, 1050));

		Consultor consultor = new Consultor(03, "Ken", "9999", 10, "barbie dreamhouse");
		System.out.println("\n===CONSULTOR===");
		System.out.println("Nome: " + consultor.getNome());
		System.out.println("ID: " + consultor.getId());
		System.out.println("Telefone: " + consultor.getTelefone());
		System.out.println("Matrícula: " + consultor.getMatricula());
		System.out.println("Endereço: " + consultor.getEndereco());
		System.out.println("Salário Líquido: " + consultor.calcularSalario(10000, 8000));
	}

}
