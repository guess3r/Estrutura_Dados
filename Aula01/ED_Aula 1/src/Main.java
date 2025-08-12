import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;


//O programa deve apresentar este prompt: ">"
//Se for digitado o caractere "?", o programa deve apresentar
//o nome do próximo cliente (caso exista), e retirá-lo da fila
//Se for digitado o comando "sair" o programa deve terminar
//Se for digitado um nome de cliente, ele deve adicioná-lo à fila,
//e apresentar na tela quantos clientes estão na sua frente


public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        boolean estado = true;
        Queue <String> fila = new ArrayDeque<>();

        while (estado){
            System.out.print("> ");
            String tecla = teclado.nextLine();
            tecla = tecla.toString();
            switch (tecla){
                case "": break;
                case "sair": estado = false; break;
                case "?": if (! fila.isEmpty()){
                    String proximo = fila.remove();
                    System.out.println(proximo);
                }
                break;
                default:
                    int num_clientes = fila.size();
                    fila.add(tecla);
                    System.out.println("Há %d clientes na sua frente\n", num_clientes);
            }
            if (tecla.equals("?")){
            }
            if (tecla.equals("sair")){
                estado = false;
            }
        }

        }
    }
