import java.util.Scanner; // Importar (antes da classe).
public class Frete {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in); // Cria aldo dentro do main
        System.out.print("Digite o valor da compra "); // Pergunta e lê.
        double valor = teclado.nextDouble(); // 
        int frete;

        
        if (valor >= 50) { // 
            frete = 0;
        } else {
            frete = 15;
        }
        System.out.println("Valor da compra: " + valor);
        System.out.println("Frete: " + frete);

        teclado.close();

    } // main    
} // class