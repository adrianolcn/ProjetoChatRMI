package org.example;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class ClientMain {

    private static final int RMI_PORT = 1094;
    private static final String SERVICE_NAME = "ChatServer";

    public static void main(String[] args) {
        String serverAddress = args.length > 0 ? args[0] : "localhost";
        Scanner scanner = new Scanner(System.in);

        ChatServerInterface server = null;
        String username = null;

        try {
            Registry registry = LocateRegistry.getRegistry(serverAddress, RMI_PORT);
            server = (ChatServerInterface) registry.lookup(SERVICE_NAME);

            System.out.print("Digite seu nome: ");
            username = scanner.nextLine().trim();

            while (username.isEmpty()) {
                System.out.print("O nome nao pode ser vazio. Digite seu nome: ");
                username = scanner.nextLine().trim();
            }

            ChatClientInterface client = new ChatClientImpl();
            server.registerClient(username, client);

            System.out.println("Conectado ao chat.");
            System.out.println("Digite /usuarios para ver quem esta na sala.");
            System.out.println("Digite /sair para encerrar.");

            while (true) {
                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("/sair")) {
                    server.unregisterClient(username);
                    username = null;
                    break;
                }

                if (message.trim().equalsIgnoreCase("/usuarios")) {
                    List<String> usernames = server.listClients();
                    System.out.println(
                            "Na sala (" + usernames.size() + "): " + String.join(", ", usernames));
                    continue;
                }

                if (!message.isBlank()) {
                    server.sendMessage(username, message);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
        } finally {
            if (server != null && username != null) {
                try {
                    server.unregisterClient(username);
                } catch (Exception ignored) {
                    // O servidor pode ja estar indisponivel.
                }
            }
            scanner.close();
            System.exit(0);
        }
    }
}
