package heranca;

public class objetosVeiculos {
    public static void main(String[] args) {
        Automovel carro = new Automovel("Toyota", "Corolla", 2022, "Prata", 4, "2.0 Flex");
        Moto moto = new Moto("Honda", "CB 500", 2023, "Vermelha", 500);

        System.out.println("Dados do Automóvel");
        carro.exibirInformacoes();

        System.out.println("Dados da Moto");
        moto.exibirInformacoes();
    }
}
