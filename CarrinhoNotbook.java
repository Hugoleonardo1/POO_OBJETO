package POO;

public class CarrinhoNotbook {
	String rodas;
	String cor;
	int nº_de_notbook;
	String notbook;
	String portas;

	public String getRodas() {
		return rodas;
	}

	public void setRodas(String rodas) {
		this.rodas = rodas;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getNº_de_notbook() {
		return nº_de_notbook;
	}

	public void setNº_de_notbook(int nº_de_notbook) {
		this.nº_de_notbook = nº_de_notbook;
	}

	public String getNotbook() {
		return notbook;
	}

	public void setNotbook(String notbook) {
		this.notbook = notbook;
	}

	public String getPortas() {
		return portas;
	}

	public void setPortas(String portas) {
		this.portas = portas;
	}
	public String empurrar() {
		return "Empurrando";
	}
	public String guardarNotbook() {
		return "Guardando Notbook";
	}
	public String abrirPortas() {
		return "Abrindo portas";
	}
	public String fecharPortas() {
		return "Fechando portas";
	}

}
