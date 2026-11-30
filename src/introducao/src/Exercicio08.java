public class Exercicio08 {
    public static void main(String[] args) {
        int numeroInicial = 1;
        int numeroFinal = 100;
        int limiteInterrupcao = 30;
        int numerosIgnorados = 0;
        int numerosImpressos = 0;
        int somaNumerosImpressos = 0;

        System.out.println("======= FILTRAGEM DE NÚMEROS =======");
        for (int i = numeroInicial; i <= numeroFinal; i++) {
            if (i == limiteInterrupcao){
                System.out.println("");
                System.out.println("Limite de interrupção atingido: " + limiteInterrupcao);
                System.out.println("");
                break;
            }
            if (i % 3 == 0) {
                numerosIgnorados++;
                continue;
            }else {
                numerosImpressos++;
                somaNumerosImpressos += i;
                System.out.println(i);
            }
        }
        System.out.println("======= RESUMO =======");
        System.out.println("Números ignorados: " + numerosIgnorados);
        System.out.println("Números impressos: " + numerosImpressos);
        System.out.println("Soma dos números impressos: " + somaNumerosImpressos);
    }
}
