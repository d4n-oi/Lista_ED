import java.util.Scanner;

class Item{
    private String nome;
    private double qtd;
    private boolean status;

    public Item(String nome, double qtd){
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

class Node{
    Item item;
    Node next;
    Node prev;

    public Node(Item item){
        this.item = item;
        this.next = null;
        this.prev = null;
    }
}

class Lista{
    private Node head;
    private Node tail;
    private int tamanho;

    public Lista(){
        this.head = null;
        this.tail = null;
        this.tamanho = 0;
    }

    public void inserir(Item novoItem){
        Node novoNo = new Node(novoItem);

        if(head == null){
            head = novoNo;
            tail = novoNo;
        } else if (novoItem.getNome().compareToIgnoreCase(head.item.getNome()) < 0){
            novoNo.next = head;
            head.prev = novoNo;
            head = novoNo;
        } else if (novoItem.getNome().compareToIgnoreCase(tail.item.getNome()) >= 0){
            tail.next = novoNo;
            novoNo.prev = tail;
            tail = novoNo;
        } else {
            Node atual = head;
            while(atual != null && novoItem.getNome().compareToIgnoreCase(atual.item.getNome()) > 0){
                atual = atual.next;
            }
            novoNo.next = atual;
            novoNo.prev = atual.prev;
            atual.prev.next = novoNo;
            atual.prev = novoNo;
        }
        System.out.println("\nInseriu " + novoItem.getNome());
        tamanho++;
    }
    
    public boolean remover(String nome){
        Node atual = head;
        while (atual != null){
            if (atual.item.getNome().equalsIgnoreCase(nome)){
                if(atual == head && atual == tail){
                    head = null;
                    tail = null;
                } else if (atual == head){
                    head = head.next;
                    head.prev = null;
                } else if (atual == tail){
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    atual.prev.next = atual.next;
                    atual.next.prev = atual.prev;
                }
                tamanho--;
                return true;
            }
            atual = atual.next;
        }
        System.out.println("\nComprou " + nome);
        return false;
    }
    
    public void imprimirInicio(){
        System.out.println("\nLista de compras do início:");
        Node atual = head;
        int comprados = 0;
        while(atual != null){
            System.out.println(atual.item);
            if(atual.item.getStatus()) comprados++;
            atual = atual.next;
        }
        System.out.println("Total: " + tamanho + " | Comprados: " + comprados);
    }

    public void imprimirFinal(){
        System.out.println("\nLista de compras do final:");
        Node atual = tail;
        int comprados = 0;
        while(atual != null){
            System.out.println(atual.item);
            if(atual.item.getStatus()) comprados++;
            atual = atual.prev;
        }
        System.out.println("Total: " + tamanho + " | Comprados: " + comprados);
    }
    
}

public class Lista_Encad {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Lista itens = new Lista();

        while(true){
            String entrada = scanner.nextLine();
            if (entrada.equalsIgnoreCase("FIM")){
                break;
            }

            String[] infos = entrada.split(" ");
            String comando = infos[0].toUpperCase();

            if (comando.equals("I")){
                itens.inserir(new Item(infos[1], Integer.parseInt(infos[2])));
            } else if (comando.equals("I")){
                itens.remover(infos[1]);
            } else if (comando.equals("P")){
                if (infos[1].equalsIgnoreCase("F")) itens.imprimirInicio();
                if (infos[1].equalsIgnoreCase("R")) itens.imprimirFinal();
            }
        }
        scanner.close();
    }
}
