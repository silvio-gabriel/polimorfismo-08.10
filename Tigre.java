package sem2.aula0810;

public class Tigre extends Animal {

	public Tigre(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}

	@Override
	public void emitirsom() {
		System.out.println("o tigre esta roncando");
	}

}
