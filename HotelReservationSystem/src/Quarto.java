public class Quarto {
    private int numero;
    private String categoria;
    private double precoDiaria;
    private boolean disponivel;

    public Quarto(int numero, String categoria, double precoDiaria) {
        this.numero = numero;
        this.categoria = categoria;
        this.precoDiaria = precoDiaria;
        this.disponivel = true; // Todo quarto começa disponível
    }

    public int getNumero() { return numero; }
    public String getCategoria() { return categoria; }
    public double getPrecoDiaria() { return precoDiaria; }
    public boolean isDisponivel() { return disponivel; }
    
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
