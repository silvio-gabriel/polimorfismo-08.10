package sem2.aula0810;

public class Leao extends Animal {

	public Leao(String nome, String sexo, String raca) {

		super(nome, sexo, raca);

	}

	@Override
	public void emitirsom() {
		System.out.println("leão esta rugindo");
	}

}
