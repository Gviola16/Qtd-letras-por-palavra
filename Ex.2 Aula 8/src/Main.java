import java.util.Scanner;
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> qtdLetras = new ArrayList<>();
        String alfabeto = ("abcdefghijklmnopqrstuvwxyz");

        for(int i=0; i<alfabeto.length(); i++){
            qtdLetras.add(0);
        }

        System.out.println("Digite uma palavra: ");
        String palavra = teclado.nextLine();

        char[] aux = palavra.toLowerCase().toCharArray();
        for(int i = 0; i < palavra.length(); i++) {
            if (aux[i] != ' ') {
                int letraPos = alfabeto.indexOf(aux[i]);
                if (letraPos != -1) {
                    int letraValor = qtdLetras.get(letraPos);
                    qtdLetras.set(letraPos, letraValor + 1);
                }
            }
        }

        for(int i=0; i<qtdLetras.size(); i++){
            System.out.printf("%s = ", alfabeto.charAt(i));
            System.out.print(qtdLetras.get(i)+" \n");

        }
    }
}