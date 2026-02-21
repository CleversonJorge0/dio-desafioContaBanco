import java.util.Scanner;
import java.util.Locale;

public class ContaTerminal {
    public static void main(String[] args) {
        // Criando o objeto scanner para ler os dados do terminal
        // Usamos o Locale.US para garantir que o saldo decimal seja aceito com ponto (.)
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // Exibição das mensagens e captura dos dados
        System.out.println("Por favor, digite o número da Agência!");
        String agencia = scanner.next();

        System.out.println("Por favor, digite o número da Conta!");
        int numero = scanner.nextInt();

        // Consumir a quebra de linha pendente após o nextInt()
        scanner.nextLine();

        System.out.println("Por favor, digite o seu Nome!");
        String nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o Saldo inicial!");
        double saldo = scanner.nextDouble();

        // Construção da mensagem utilizando concatenação
        // Exemplo utilizando o operador + e o método concat
        String mensagemSaida = "Olá ".concat(nomeCliente)
                .concat(", obrigado por criar uma conta em nosso banco, sua agência é ")
                .concat(agencia)
                .concat(", conta ")
                .concat(String.valueOf(numero))
                .concat(" e seu saldo ")
                .concat(String.valueOf(saldo))
                .concat(" já está disponível para saque");

        // Exibição da mensagem final
        System.out.println("\n--- Resumo da Conta ---");
        System.out.println(mensagemSaida);

        // Fechando o scanner
        scanner.close();
    }
}
