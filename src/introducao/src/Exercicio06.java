public class Exercicio06 {
    public static void main(String[] args) {
        double saldoInicial = 1000;
        double depositoMensal = 750;
        double metaFinanceira = 5000;
        int mesesNecessarios = 0;
        double saldo = saldoInicial;

        System.out.println("======= SIMULAÇÃO DE INVESTIMENTO =======");
        System.out.println("Saldo inicial: R$" + saldoInicial);
        System.out.println("Meta financeira: R$" + metaFinanceira);
        System.out.println("");

        while (saldo < metaFinanceira){
            mesesNecessarios++;
            saldo += depositoMensal;
            System.out.println("Mês " + mesesNecessarios + ": R$ " + saldo);
        }

        double valorExcedente = saldo - metaFinanceira;

        System.out.println("");
        System.out.println("======= RESUMO =======");
        System.out.println("Meta atingida!");
        System.out.println("Meses necessários: " + mesesNecessarios);
        System.out.println("Saldo final: " + saldo);
        System.out.println("Valor Excedente: R$" + valorExcedente);
    }
}
