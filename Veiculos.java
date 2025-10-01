package heranca;

public abstract class Veiculos {
	
	    private String marca;
	    private String modelo;
	    private int ano;
	    private String cor;

	    public Veiculos(String marca, String modelo, int ano, String cor) {
	        this.marca = marca;
	        this.modelo = modelo;
	        this.ano = ano;
	        this.cor = cor;
	    }

	    public String getMarca() {
	        return marca;
	    }

	    public String getModelo() {
	        return modelo;
	    }

	    public int getAno() {
	        return ano;
	    }

	    public String getCor() {
	        return cor;
	    }

	    public void exibirInformacoes() {
	        System.out.println("Marca: " + marca);
	        System.out.println("Modelo: " + modelo);
	        System.out.println("Ano: " + ano);
	        System.out.println("Cor: " + cor);
	    }
	}


