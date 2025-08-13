package POO;

public class ObjetosCarro {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		Carro carro2 = new Carro();
		
		//Objeto 1
		carro1.setMarca("Toyota Corolla");
		carro1.setAno(2010);
		carro1.setCor("Vermelho");
		carro1.setLargura(1780);
		carro1.setAltura(1455);
		
		//Objeto 2
		carro2.setMarca("Fiat uno");
		carro2.setAno(2000);
		carro2.setCor("Azul");
		carro2.setLargura(1636);
		carro2.setAltura(1480);
		
		//Get com sysout para mostrar na tela
		System.out.println("====OBJETO 1====");
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getAno());
		System.out.println(carro1.getCor());
		System.out.println(carro1.getLargura());
		System.out.println(carro1.getAltura());
		System.out.println(carro1.acelerar());

		System.out.println("====OBJETO 2====");
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getAno());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getLargura());
		System.out.println(carro2.getAltura());
		System.out.println(carro2.acionarLimpador());
	}

}
