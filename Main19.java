package main19;
import java.util.*;
import java.io.Console;
import main19.AuthApp.User;

public class Main19 {

    
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);
        AuthSystem auth = new AuthSystem();

        // --- Usuários de exemplo (troque ou adicione quantos quiser) ---
        auth.addUser(new User("anthony", "senha123"));
        auth.addUser(new User("maria", "qwe123"));
        // ---------------------------------------------------------------

        final int MAX_ATTEMPTS = 2; // limite de tentativas
        int attemptsLeft = MAX_ATTEMPTS;

        System.out.println("=== Sistema de Autenticação Simples ===");

        while (attemptsLeft > 0) {
            System.out.print("Nome: ");
            String name = sc.nextLine().trim();

            // Tenta usar Console para esconder senha (se disponível).
            String password;
            Console console = System.console();
            if (console != null) {
                char[] pwd = console.readPassword("Senha: ");
                password = new String(pwd);
            } else {
                // fallback: em IDEs/terminals onde Console é nulo
                System.out.print("Senha: ");
                password = sc.nextLine();
            }

            if (auth.authenticate(name, password)) {
                System.out.println("Acesso autorizado. Bem-vindo, " + name + "!");
                sc.close();
                return;
            } else {
                attemptsLeft--;
                if (attemptsLeft > 0) {
                    System.out.println("Credenciais incorretas. Você tem " + attemptsLeft + " tentativa(s) restante(s).");
                } else {
                    // mensagem pedida pelo usuário
                    System.out.println("Limite de acertos vencidos, tente mais tarde!");
                }
            }
        }

        sc.close();
  
    }
    
}
