package sem2.aula0810;

public class Cachorro extends Animal {

	public Cachorro(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}

	@Override
	public void emitirsom() {
		System.out.println("o cachorro esta auau");
	}

}
