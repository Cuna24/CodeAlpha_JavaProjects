public class Reserva {
    private String nomeHospede;
    private Quarto quarto;
    private int noites;
    private double valorTotal;

    public Reserva(String nomeHospede, Quarto quarto, int noites) {
        this.nomeHospede = nomeHospede;
        this.quarto = quarto;
        this.noites = noites;
        this.valorTotal = quarto.getPrecoDiaria() * noites;
    }

    public String getNomeHospede() { return nomeHospede; }
    public Quarto getQuarto() { return quarto; }
    public double getValorTotal() { return valorTotal; }

    public void exibirDetalhes() {
        System.out.println("\n--- DETALHES DA RESERVA ---");
        System.out.println("Hóspede: " + nomeHospede);
        System.out.println("Quarto: Nº " + quarto.getNumero() + " (" + quarto.getCategoria() + ")");
        System.out.println("Duração: " + noites + " noites");
        System.out.printf("Valor Total: R$ %.2f\n", valorTotal);
        System.out.println("---------------------------");
    }
}
