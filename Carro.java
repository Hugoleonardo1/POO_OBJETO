package POO;

public class Carro {
	String marca;
	int ano;
	String cor;
	int largura;
	int altura;

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getLargura() {
		return largura;
	}

	public void setLargura(int largura) {
		this.largura = largura;
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		this.altura = altura;
	}
	public String acelerar() {
		return "Acelerando";
	}
	public String estacionar() {
		return "Estacionando";
	}
	public String acionarLimpador() {
		return "Limpador ligado";
	}
	public int acionarTurbo() {
		return 125;
	}
	
}
