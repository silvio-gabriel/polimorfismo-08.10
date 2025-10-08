package sem2.aula0810;

public class Gato extends Animal {

	public Gato(String nome, String sexo, String raca) {

		super(nome, sexo, raca);
	}

	@Override
	public void emitirsom() {

		System.out.println("o gata ta miau miau");

	}
}
