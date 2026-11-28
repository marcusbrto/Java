public class EstruturasDERepeticao_PT4_06 {
    public static void main(String[] args) {
        // dado o valor de um carro, descubra quantas vezes ele pode ser parcelado
        // condição: valorParcela >= 1000

        double valorTotal = 30000;
        for (int parcela = 1; parcela <= valorTotal; parcela++) {
            double valorParcela = valorTotal / parcela;
            if (valorParcela >= 1000){
                System.out.printf("Parcela %d R$ %.2f%n", parcela, valorParcela);
            }else{
                break;
            }
        }
    }
}
