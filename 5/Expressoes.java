import java.util.Scanner;
import java.util.Stack;

public class Expressoes {
    public static boolean verify(String expressao){
        Stack<Character> pilha = new Stack<>();

        for(int i = 0; i < expressao.length(); i++){
            char atual = expressao.charAt(i);

            if (atual == '(' || atual == '[' || atual == '{'){
                pilha.push(atual);
            } else if (atual == ')' || atual == ']' || atual == '}'){
                if(pilha.isEmpty()){
                    return false;
                }

                char topo = pilha.pop();

                if(atual == ')' && topo != '(') return false;
                if(atual == ']' && topo != '[') return false;
                if(atual == '}' && topo != '{') return false;
            }
        }
        return pilha.isEmpty();
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        while(true){
            String linha = scanner.nextLine();

            if(linha.equals("###")){
                break;
            }

            if(verify(linha)){
                System.out.println("Es+xpressão OK");
            } else {
                System.out.println("Expressão inválida");
            }
        }
        scanner.close();
    }
}
