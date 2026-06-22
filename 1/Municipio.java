import java.util.ArrayList;
import java.util.Scanner;

class Informacoes{
    private String nome;
    private int populacao;
    private double area;
    private double idh;

    public Informacoes(String nome, int populacao, double area, double idh){
        this.nome = nome;
        this.populacao = populacao;
        this.area = area;
        this.idh = idh;
    }

    public String getNome(){return nome;}
    public int getPopulacao(){return populacao;}
    public double getArea(){return area;}
    public double getIdh(){return idh;}

    @Override
    public String toString(){
        return nome + " " + populacao + " " + area + " " + idh;
    }
}

public class Municipio{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<Informacoes> listaInformacoes = new ArrayList<>();

        System.out.println("*-*- Leitura dos Dados *-*-");

        while(true){
            System.out.print("*-*-Digite as informações do Município (ou XXX para encerrar): ");
            String municipio = scanner.nextLine();

            if (municipio.equalsIgnoreCase("XXX")){
                break;
            }

            String[] dados = municipio.split(" ");
            Informacoes i = new Informacoes(dados[0], Integer.parseInt(dados[1]), 
                                        Double.parseDouble(dados[2]),
                                        Double.parseDouble(dados[3]));
            listaInformacoes.add(i);
            System.out.println();
        }

        System.out.println("\n*-*- Todos municípios *-*-");
        System.out.println("*-*-------------------*-*-");
        for (Informacoes i : listaInformacoes){
            System.out.println(i);
        }

        System.out.print("\n*-*-Informe um valor idh como base: ");
        double valorIdh = scanner.nextDouble();

        System.out.println("\n*-*- Municipios com idh <= " + valorIdh + "*-*-");
        System.out.println("*-*----------------------------------------*-*-");
        for (Informacoes i : listaInformacoes){
            if(i.getIdh() <= valorIdh){
                System.out.println(i);
            }
        }
        scanner.close();
    }
}