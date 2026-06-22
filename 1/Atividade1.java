import java.util.ArrayList;
import java.util.Scanner;

class Produto{
    private String nome;
    private int quantidade;
    private double preco;
    private double nota;

    public Produto(String nome, int quatidade, double preco, double nota){
        this.nome = nome;
        this.quantidade = quatidade;
        this.preco = preco;
        this.nota = nota;
    }

    public String getNome(){return nome;}
    public int getQuantidade(){return quantidade;}
    public double getPreco(){return preco;}
    public double getNota(){return nota;}

    @Override
    public String toString(){
        return nome + " " + quantidade + " " + preco + " " + nota;
    }
}

public class Atividade1{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<Produto> listaProdutos = new ArrayList<>();

        System.out.println("-- Leitura dos Dados --");

        while (true){
            System.out.print("Digite as informações do produto (ou XXX para encerrar):");
            String produto = scanner.nextLine();

            if (produto.equalsIgnoreCase("XXX")){
                break;
            }

            Produto p = new Produto(produto, Integer.parseInt(produto.split(" ")[1]), 
                                Double.parseDouble(produto.split(" ")[2]), 
                                Double.parseDouble(produto.split(" ")[3]));
            listaProdutos.add(p);
            System.out.println();
        }

        System.out.println("\n-- Todos Produtos --");
        System.out.println("---------------------------");
        for (Produto p : listaProdutos){
            System.out.println(p);  
        }

        System.out.print("\nInforme um valor de nota para filtrar os produtos: ");
        double notaFiltro = scanner.nextDouble();

        System.out.println("\nProdutos com nota <= " + notaFiltro);
        System.out.println("---------------------------");
        for (Produto p : listaProdutos){
            if(p.getNota() <= notaFiltro){
                System.out.println(p);
            }
        }

        scanner.close();
    }
}
