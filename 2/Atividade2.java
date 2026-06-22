import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

class Tarefa{
    private String id;
    private String nome;
    private double horas;
    private int prioridade;

    public Tarefa(String id, String nome, double horas, int prioridade){
        this.horas = horas;
        this.id = id;
        this.nome = nome;
        this.prioridade = prioridade;
    }

    public String getId(){return id;}
    public String getNome(){return nome;}
    public double getHoras(){return horas;}
    public int getPrioridade(){return prioridade;}

    @Override
    public String toString(){
        return id + " " + nome + " " + horas + " " + prioridade;
    }
}

public class Atividade2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        LinkedList<Tarefa> tarefas = new LinkedList<>();

        System.out.println("**- Insira as Tarefas -**");
        while(true){
            String linha = scanner.nextLine();
            if(linha.equalsIgnoreCase("XXX")){
                break;
            }

            String[] dados = linha.split(" ");

            Tarefa t = new Tarefa(dados[0], dados[1], 
                            Double.parseDouble(dados[2]), 
                            Integer.parseInt(dados[3]));
            tarefas.add(t);
        }

        System.out.println("\n**- Lista inteira -**");
        System.out.println("------------------------");
        for (Tarefa t : tarefas){
            System.out.println(t);
        }

        System.out.println("\n**- Digite de quem deseja retirar tarefas -**");
        String nomeFora = scanner.nextLine();

        Iterator<Tarefa> iterator = tarefas.iterator();
        while(iterator.hasNext()){
            Tarefa t = iterator.next();
            if(t.getNome().equalsIgnoreCase(nomeFora)){
                iterator.remove();
            }
        }
        System.out.println("\n**- Nova Lista -**");
        System.out.println("------------------------");
        for (Tarefa t : tarefas){
            System.out.println(t);
        }

        scanner.close();
    }
}
