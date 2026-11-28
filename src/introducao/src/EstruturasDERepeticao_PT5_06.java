public class EstruturasDERepeticao_PT5_06 {
    public static void main(String[] args) {

        double valorTotal = 30000;

        for (int parcela = 30000; parcela >= 1; parcela--) {
            double valorParcela = valorTotal / parcela;

            if (valorParcela < 1000) {
                continue;
            }
            System.out.printf("Parcela %d R$ %.2f%n", parcela, valorParcela);
        }
    }
}
