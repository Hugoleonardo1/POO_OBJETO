package POO;

public class ObjetosCarrinhoNotbook {

	public static void main(String[] args) {
		CarrinhoNotbook notbook1 = new CarrinhoNotbook();
		CarrinhoNotbook notbook2 = new CarrinhoNotbook();

		notbook1.setRodas("Rodas");
		notbook1.setCor("Cinza");
		notbook1.setNº_de_notbook(32);
		notbook1.setNotbook("Notbook");
		notbook1.setPortas("Portas");

		notbook2.setRodas("Rodas de borracha");
		notbook2.setCor("Azul");
		notbook2.setNº_de_notbook(16);
		notbook2.setNotbook("Notbook");
		notbook2.setPortas("Portas de metal");

		System.out.println("------------------");
		System.out.println(notbook1.getRodas());
		System.out.println(notbook1.getCor());
		System.out.println(notbook1.getNº_de_notbook());
		System.out.println(notbook1.getNotbook());
		System.out.println(notbook1.getPortas());
		System.out.println(notbook1.empurrar());
		System.out.println(notbook1.abrirPortas());

		System.out.println("------------------");
		System.out.println(notbook2.getRodas());
		System.out.println(notbook2.getCor());
		System.out.println(notbook2.getNº_de_notbook());
		System.out.println(notbook2.getNotbook());
		System.out.println(notbook2.getPortas());
		System.out.println(notbook2.guardarNotbook());
		System.out.println(notbook2.fecharPortas());

	}

}
