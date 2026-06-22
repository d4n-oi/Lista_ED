import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

class Aln{
    private String ra;
    private String siglaDisc;
    private double notas;
    private int faltas;

    public Aln(String ra, String siglaDisc, double notas, int faltas){
        this.ra = ra;
        this.siglaDisc = siglaDisc;
        this.faltas = faltas;
        this.notas = notas;
    }

    public String getRa(){return ra;}
    public String getSiglaDisc(){return siglaDisc;}
    public double getNotas(){return notas;}
    public int getFaltas(){return faltas;}

    @Override
    public String toString(){
        return ra + " " + siglaDisc + " " + notas + " " + faltas;
    }
}

public class Alunos {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        LinkedList<Aln> alunos = new LinkedList<>();

        System.out.println("**- Lista de alunos -**");
        while(true){
            String linha = scanner.nextLine();

            if(linha.equalsIgnoreCase("XXX")){
                break;
            }

            String[] dados = linha.split(" ");

            Aln t = new Aln(dados[0],dados[1],
                        Double.parseDouble(dados[2]),
                        Integer.parseInt(dados[3]));
            alunos.add(t);
        }

        System.out.println("**- Lista original -**");
        System.out.println("----------------------");
        for(Aln a: alunos){
            System.out.println(a);
        }
        
        System.out.println("**- Digite uma sigla para retirar -**");
        String nomeFora = scanner.nextLine();

        Iterator<Aln> iterator = alunos.iterator();
        while(iterator.hasNext()){
            Aln a = iterator.next();
            if(a.getSiglaDisc().equalsIgnoreCase(nomeFora)){
                iterator.remove();
            }
        }

        System.out.println("**- Nova Lista -**");
        System.out.println("------------------");
        for(Aln a : alunos){
            System.out.println(a);
        }

        scanner.close();
    }
}
