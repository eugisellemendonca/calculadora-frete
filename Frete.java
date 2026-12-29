public class Frete {
    public static void main(String[] args) {

        int compra = 50;
        int frete;

        if (compra >= 50) {
            frete = 0;
        } else {
            frete = 10;
        }
        System.out.println("Valor da compra: " + compra);
        System.out.println("Frete: " + frete);

    } // main
} // class