public class Exercicio07 {
    public static void main(String[] args) {
        int senhaCorreta =1234;
        int senhaInformada = 5678;
        int tentativas = 0;
        int limiteTentativas = 5;
        boolean statusAcesso = false;

        System.out.println("======= SISTEMA DE AUTENTICAÇÃO =======");
        do {
            tentativas++;
            if(senhaInformada == senhaCorreta){
                System.out.println("Tentativa " + tentativas + ": Senha correta");
                statusAcesso = true;
                break;
            }else{
                System.out.println("Tentativa " + tentativas + ": Senha incorreta");
            }
        }while (tentativas < limiteTentativas);

        System.out.println("");
        System.out.println("======= RESUMO =======");
        System.out.println("Tentativas realizadas: " + tentativas);
        if (statusAcesso) {
            System.out.println("Status: Acesso autorizado");
        }else{
            System.out.println("Status: Acesso bloqueado");
        }
    }
}
