package heranca;

public class Moto extends Veiculos {
    private int cilindrada;

    public Moto(String marca, String modelo, int ano, String cor, int cilindrada) {
        super(marca, modelo, ano, cor);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }
}
