import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Lista {
    private String nome;
    private double qtd;
    private boolean status;

    public Lista(String nome, double qtd){
        this.nome = nome;
        this.qtd = qtd;
        this.status = false;
    }

    public String getNome(){return nome;}
    public double getQtd(){return qtd;}
    public boolean getStatus(){return status;}
    public void setStatus(boolean status){this.status = status;}

    @Override
    public String toString(){
        return nome + "\t" + qtd + " " + status;
    }
}

public class Lista_Compras {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<Lista> itens = new ArrayList<>();

        System.out.println("**- Lista de compras -**");
        while(in.hasNextLine()){
            String entrada = in.nextLine();

            if(entrada.equalsIgnoreCase("FIM")){
                int emFalta = 0;
                for(Lista l : itens){
                    if(!l.getStatus()) emFalta++;
                }
                System.out.println("Fim do programa (" + emFalta + " itens sem comprar)");
                break;
            }

            String[] infos = entrada.split(" ");
            String comando = infos[0].toUpperCase();

            if(comando.equals("I")){
                try {
                    String nome = infos[1];
                    double qtd = Double.parseDouble(infos[2]);
                    boolean existe = false;
                    
                    for(Lista l : itens){
                        if(l.getNome().equalsIgnoreCase(nome)){
                            existe = true;
                            break;
                        }
                    }
                    
                    if(existe){
                        System.out.println("\nErro: " + nome + " já está na lista");
                    } else {
                        Lista novoitem = new Lista(nome, qtd);
                        itens.add(novoitem);
    
                        Collections.sort(itens, Comparator.comparing(Lista::getNome));
                        System.out.println("\nIncluiu " + nome);
                    }

                } catch (Exception e) {
                    System.out.println("\nNão foi possível incluir");
                }
                
            } else if(comando.equals("A")) {
                String nome = infos[1];
                boolean comprado = false;

                for (Lista l : itens) {
                    if (l.getNome().equalsIgnoreCase(nome)) {
                        comprado = true;
                        
                        if (l.getStatus()) {
                            System.out.println("Erro: " + nome + " ja foi comprado");
                        } else {
                            l.setStatus(true);
                            System.out.println("Comprou " + nome);
                        }
                        break;
                    }
                }
                if (!comprado) {
                    System.out.println("Não foi possível atualizar");
                }
            } else if (comando.equals("P")){
                String sentido = infos[1].toUpperCase();
                int comprados = 0;
                for (Lista l : itens){
                    if(l.getStatus()){
                        comprados++;
                    }
                }
                
                if(sentido.equals("F")){
                    System.out.println("\nLista de compras do início");
                    for(int i = 0; i < itens.size(); i++){
                        System.out.println(itens.get(i));
                    }
                    System.out.println("Total de itens: " + itens.size() + " Total comprado: " + comprados );
                } else if (sentido.equals("R")){
                    System.out.println("\nLista de compras do final");
                    for(int i = itens.size() - 1; i >= 0 ; i--){
                        System.out.println(itens.get(i));
                    }
                    System.out.println("Total de itens: " + itens.size() + " Total comprado: " + comprados);
                }
                
            } else if (comando.equals("X")){
                String nome = infos[1];
                boolean sucesso = false;
                
                for(Lista l : itens){
                    if(l.getNome().equalsIgnoreCase(nome)){
                        System.out.println("\nRemoveu " + nome);
                        itens.remove(l);
                        sucesso = true;
                        break;
                    }
                }
                if(!sucesso){
                    System.out.println("\nNão foi possível remover");
                }
            }
        }
        in.close();
    }
}
