import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Visitante visitante = new Visitante();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, visitante! Qual o seu nome?");
        visitante.setNome(scanner.nextLine());
        System.out.println("E sua idade?");
        visitante.setIdade(scanner.nextInt());

        System.out.println("Bem-Vindo(a), " + visitante.getNome());
        System.out.println("""
                Escolha qual sala desejas visitar:
                1. Sala do Fundador
                2. Sala das Versões
                3. Sala das Curiosidades
                """);
        int escolha = scanner.nextInt();

        switch (escolha){
            case 1 -> {
                Sala sala1 = new SalaFundadores();
                sala1.setNome("Sala do Fundador do Java");
                sala1.setAnoCriacao(2020);
                visitante.explorarSala(sala1);
            }
            case 2 -> {
                Sala sala2 = new SalaVersoes();
                sala2.setNome("Sala de Versões do Java");
                sala2.setAnoCriacao(2022);
                visitante.explorarSala(sala2);
            }
            case 3 -> {
                Sala sala3 = new SalaCuriosidades();
                sala3.setNome("Sala de Curiosidades sobre o Java");
                sala3.setAnoCriacao(2025);
                visitante.explorarSala(sala3);
            }
            default -> System.out.println("Opção Inválida.");
        }

    }
}