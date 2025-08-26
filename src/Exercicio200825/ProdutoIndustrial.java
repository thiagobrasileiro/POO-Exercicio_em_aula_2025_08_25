package Exercicio200825;

public class ProdutoIndustrial {
    private String codigo;
    private String nome;
    private double peso;
    private double precoDeCusto;
    private double precoDeVenda;
    public void calcularPrecoDeVenda(){
        precoDeVenda = precoDeCusto * 1.3;
    }

    @Override
    public String toString() {
        return "ProdutoIndustrial{" +
                "codigo='" + codigo + '\'' +
                ", nome='" + nome + '\'' +
                ", peso=" + peso +
                ", precoDeCusto=" + precoDeCusto +
                ", precoDeVenda=" + precoDeVenda +
                '}';
    }
}
