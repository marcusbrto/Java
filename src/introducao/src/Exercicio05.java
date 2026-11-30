public class Exercicio05 {
    public static void main(String[] args) {
      int numeroInicial = 1;
      int numeroFinal = 10;
      int contadorPar = 0;
      int somaPar = 0;
      int contadorImpar = 0;

      System.out.println("====== NÚMEROS PARES ======");
        for (int i = numeroInicial; i <= numeroFinal; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
                somaPar += i;
                contadorPar++;
            } else {
                contadorImpar++;
            }
        }
        System.out.println("====== RESUMO ======");
        System.out.println("Quantidade de pares: " + contadorPar);
        System.out.println("Quantidade de impares: " + contadorImpar);
        System.out.println("Soma dos números pares: " + somaPar);
        System.out.println("====================");
    }
}
