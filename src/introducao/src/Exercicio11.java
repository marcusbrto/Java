public class Exercicio11 {
    public static void main(String[] args) {
        String[] filiais = {"Coité", "Feira de Santana", "Salvador"};

        double[][] vendas = {
                {1500.0, 2300.0, 1800.0, 2100.0},
                {3200.0, 2800.0, 3500.0, 2900.0},
                {4100.0, 3900.0, 4500.0, 4200.0}
        };

        double metaMensal = 10000.0, somaFaturamentoMensal,mediaSemanal,faturamentoGeral = 0, maiorFaturamento = 0;

        int atingiuMeta = 0, naoAtingiuMeta = 0;
        String nomeMaiorFaturamento = "";

        System.out.println("======= RELATÓRIO DE VENDAS =======");
        System.out.println("");

        for (int i = 0; i < filiais.length; i++) {
            somaFaturamentoMensal = 0;
            System.out.println("Filial: " + filiais[i]);
            for (int j = 0; j < vendas[i].length; j++) {
                System.out.println("Semana " + (j+1) + " R$ " + vendas[i][j]);
                somaFaturamentoMensal += vendas[i][j];
            }
            faturamentoGeral += somaFaturamentoMensal;
            System.out.println("Faturamento mensal: " + somaFaturamentoMensal);
            System.out.println("Media semanal: " + (somaFaturamentoMensal / vendas[i].length));
            if (somaFaturamentoMensal >= metaMensal){
                System.out.println("Meta: Atingida");
                atingiuMeta++;
            }else{
                System.out.println("Meta: Não atingida");
                naoAtingiuMeta++;
            }
            System.out.println("");
            if (i == 0 || somaFaturamentoMensal > maiorFaturamento) {
                maiorFaturamento = somaFaturamentoMensal;
                nomeMaiorFaturamento = filiais[i];
            }
        }

        System.out.println("");
        System.out.println("======= RESUMO GERAL =======");
        System.out.println("Total de filiais " + filiais.length);
        System.out.println("Faturamento geral: R$" + faturamentoGeral);
        System.out.println("Filiais que atingiram a meta: " + atingiuMeta);
        System.out.println("Filiais que não atingiram a meta: " + naoAtingiuMeta);
        System.out.println("Filial com maior faturamento: " + nomeMaiorFaturamento);
        System.out.println("Maior faturamento: R$" + maiorFaturamento);
    }
}