
public class Main {
    public static void main(String[] args) {

        Veiculo carro = new Carro("Fiat", "Cronos", 2021, 4);
        Veiculo moto = new Moto("Honda", "CG 160", 2024, 160);

        System.out.println("=== CARRO ===");
        carro.exibirDetalhes();
        carro.calcularAutonomia();

        System.out.println();

        System.out.println("=== MOTO ===");
        moto.exibirDetalhes();
        moto.calcularAutonomia();
    }
}
