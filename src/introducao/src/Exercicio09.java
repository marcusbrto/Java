public class Exercicio09 {
    public static void main(String[] args) {
        int estoqueInicial = 20;
        int estoqueMinimo = 10;
        int quantidadePorVenda = 2;
        double minParaDesconto = 5;
        double precoUnitario = 25.00;
        double percentualDesconto = 10.0 / 100.0;
        int estoqueAtual = estoqueInicial;
        int qntVendas = 0;
        double faturamentoBruto = 0, faturamentoLiquido = 0;


        System.out.println("======= CONTROLE DE ESTOQUE =======");
        System.out.println("Estoque inicial: " + estoqueInicial);
        System.out.println("Estoque mínimo: " + estoqueMinimo);
        System.out.println("Preço unitário: " + precoUnitario);
        System.out.println("");

        double valorVenda = 0,valorLiquido = 0, porcetagemDescontoVenda = 0;
        while(estoqueAtual > estoqueMinimo){
            if ((estoqueAtual - quantidadePorVenda) < estoqueMinimo){
                System.out.println("");
                System.out.println("Venda interrompida: estoque insuficiente.");
                System.out.println("");
                break;
            }

            estoqueAtual -= quantidadePorVenda;
            valorVenda = precoUnitario * quantidadePorVenda;
            faturamentoBruto += valorVenda;
            valorLiquido = valorVenda;
            qntVendas++;

            if (quantidadePorVenda >= minParaDesconto){
                porcetagemDescontoVenda = valorVenda * percentualDesconto;
                valorLiquido -= porcetagemDescontoVenda;
                faturamentoLiquido += valorLiquido;
                System.out.println("Venda " + qntVendas + " | Valor: R$"
                        + valorVenda + " | Valor com desconto: R$"
                        + valorLiquido + " | Estoque: " + estoqueAtual);
            }else {
                faturamentoLiquido += valorVenda;
                System.out.println("Venda " + qntVendas + " | Valor: R$"
                        + valorVenda +
                        " | Estoque: " + estoqueAtual);
            }

            valorVenda = 0;

        }

        System.out.println("======= RESUMO =======");
        System.out.println("Venda realizadas: " + qntVendas);
        System.out.println("Unidades vendidas: " + (qntVendas * quantidadePorVenda));
        System.out.println("Estoque restante: " + estoqueAtual);
        System.out.println("Faturamento bruto: R$" + faturamentoBruto);
        System.out.println("Descontos concedidos: R$" + (faturamentoBruto - faturamentoLiquido));
        System.out.println("Faturamento liquído: R$" + faturamentoLiquido);
    }
}