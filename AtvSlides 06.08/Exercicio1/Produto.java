package Exercicio1;

public class Produto {

    private String nome;
    private double preco;

    public Produto() {
        this.nome = "";
        this.preco = 0.0;
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        if (preco < 0) {
            System.out.println("Preço inválido!");
            this.preco = 0.0;
        } else {
            this.preco = preco;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            System.out.println("Preço inválido!");
            this.preco = 0.0;
        } else {
            this.preco = preco;
        }
    }

    public static void main(String[] args) {

        Produto p1 = new Produto();
        p1.setNome("Camiseta");
        p1.setPreco(50.0);
        System.out.println("Produto: " + p1.getNome() + " - Preço: R$" + p1.getPreco());

        Produto p2 = new Produto("Tênis", 150.0);
        System.out.println("Produto: " + p2.getNome() + " - Preço: R$" + p2.getPreco());

        Produto p3 = new Produto("Boné", -20.0);
        System.out.println("Produto: " + p3.getNome() + " - Preço: R$" + p3.getPreco());
    }
}
