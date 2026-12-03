public class Exercicio10 {
    public static void main(String[] args) {
        double[] notas = {7, 8, 9, 10};
        double mediaMinima = 7.5 ,somaNotas = 0,maiorNota = notas[0],menorNota = notas[0];
        int quantidadeAlunos = notas.length,aprovados = 0,reprovados = 0;

        System.out.println("======= DESEMPENHO ESCOLAR =======");
        System.out.println("");
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (notas[i] >= mediaMinima) {
                System.out.println("Aluno " + (i + 1) + " | Nota: " + notas[i] + " | Aprovado");
                aprovados++;
            }else{
                System.out.println("Aluno " + (i + 1) + " | Nota: " + notas[i] + " | Reprovado");
                reprovados++;
            }
            somaNotas += notas[i];
            if(notas[i] > maiorNota){
                maiorNota = notas[i];
            }
            if (notas[i] < menorNota) {
                menorNota = notas[i];
            }
        }

        double percentualAprovacao = ((double)aprovados / quantidadeAlunos) * 100.0;

        System.out.println("");
        System.out.println("======= RESUMO DA TURMA =======");
        System.out.println("Total de alunos: " + quantidadeAlunos);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Média geral: " + somaNotas / quantidadeAlunos);
        System.out.println("Maior nota: " + maiorNota);
        System.out.println("Menor nota: " + menorNota);
        System.out.println("Percentual de aprovação: " + percentualAprovacao + "%");
        System.out.println("================================");
    }
}