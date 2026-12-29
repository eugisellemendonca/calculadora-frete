public class Frete {
    public static void main(String[] args) {

        int compra = 40;
        int frete;

        if (compra >= 50) {
            frete = 0;
        } else {
            frete = 15;
        }
        System.out.println("Valor da compra: " + compra);
        System.out.println("Frete: " + frete);

    } // main
} // class