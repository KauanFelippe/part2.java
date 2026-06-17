 · JAVA
import java.util.Scanner;
import javax.swing.JOptionPane;
 
public class main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(
            null,
            "Sistema do evento"
        );
 
        Scanner entrada = new Scanner(System.in);
 
        // Evento 1
        System.out.println("=== Evento 1 ===");
        System.out.print("Digite o codigo: ");
        int codigo1 = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Nome do evento: ");
        String nome1 = entrada.nextLine();
        System.out.print("Local: ");
        String local1 = entrada.nextLine();
        System.out.print("Valor do ingresso: ");
        double ingresso1 = entrada.nextDouble();
        System.out.print("Quantidade de vagas disponiveis: ");
        int vagas1 = entrada.nextInt();
        System.out.print("Carga horaria: ");
        double horario1 = entrada.nextDouble();
        Funcionario estoque1 = new Funcionario(
            codigo1, nome1, local1, ingresso1, vagas1, horario1);
 
        // Evento 2
        System.out.println("=== Evento 2 ===");
        System.out.print("Digite o codigo: ");
        int codigo2 = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Nome do evento: ");
        String nome2 = entrada.nextLine();
        System.out.print("Local: ");
        String local2 = entrada.nextLine();
        System.out.print("Valor do ingresso: ");
        double ingresso2 = entrada.nextDouble();
        System.out.print("Quantidade de vagas disponiveis: ");
        int vagas2 = entrada.nextInt();
        System.out.print("Carga horaria: ");
        double horario2 = entrada.nextDouble();
        Funcionario estoque2 = new Funcionario(
            codigo2, nome2, local2, ingresso2, vagas2, horario2);
 
        // Evento 3
        System.out.println("=== Evento 3 ===");
        System.out.print("Digite o codigo: ");
        int codigo3 = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Nome do evento: ");
        String nome3 = entrada.nextLine();
        System.out.print("Local: ");
        String local3 = entrada.nextLine();
        System.out.print("Valor do ingresso: ");
        double ingresso3 = entrada.nextDouble();
        System.out.print("Quantidade de vagas disponiveis: ");
        int vagas3 = entrada.nextInt();
        System.out.print("Carga horaria: ");
        double horario3 = entrada.nextDouble();
        Funcionario estoque3 = new Funcionario(
            codigo3, nome3, local3, ingresso3, vagas3, horario3);
 
        // Exibicao de dados - Evento 1
        System.out.println("\n=== Evento 1 ===");
        estoque1.exibirDados();
        System.out.println("Situacao das vagas: " + estoque1.situacaoVagas());
        if (estoque1.podeReceberDesconto()) {
            System.out.printf("Promocao: este evento tem 10%% de desconto! Valor com desconto: R$ %.2f%n",
                estoque1.calcularValorComDesconto());
        } else {
            System.out.println("Este evento nao tem desconto promocional.");
        }
 
        // Exibicao de dados - Evento 2
        System.out.println("\n=== Evento 2 ===");
        estoque2.exibirDados();
        System.out.println("Situacao das vagas: " + estoque2.situacaoVagas());
        if (estoque2.podeReceberDesconto()) {
            System.out.printf("Promocao: este evento tem 10%% de desconto! Valor com desconto: R$ %.2f%n",
                estoque2.calcularValorComDesconto());
        } else {
            System.out.println("Este evento nao tem desconto promocional.");
        }
 
        // Exibicao de dados - Evento 3
        System.out.println("\n=== Evento 3 ===");
        estoque3.exibirDados();
        System.out.println("Situacao das vagas: " + estoque3.situacaoVagas());
        if (estoque3.podeReceberDesconto()) {
            System.out.printf("Promocao: este evento tem 10%% de desconto! Valor com desconto: R$ %.2f%n",
                estoque3.calcularValorComDesconto());
        } else {
            System.out.println("Este evento nao tem desconto promocional.");
        }
 
        entrada.close();
    }
}
 