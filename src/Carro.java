public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Número de portas: " + numeroPortas);
    }

    @Override
    public void calcularAutonomia() {
        System.out.println("Um carro de passeio roda cerca de 500km com um tanque cheio.");
    }
}
