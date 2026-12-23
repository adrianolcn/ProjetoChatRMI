package org.example;

import java.rmi.RemoteException;
import java.rmi.ServerException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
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

            ChatClientInterface client = new ChatClientImpl();
            username = registrar(scanner, server, client);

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

    /**
     * Pede um nome ate o servidor aceitar e so entao o devolve. Quem chama nunca
     * fica com um nome recusado, que pertence a outro participante e nao pode
     * ser usado para sair da sala.
     */
    private static String registrar(
            Scanner scanner, ChatServerInterface server, ChatClientInterface client)
            throws RemoteException {
        System.out.print("Digite seu nome: ");

        while (true) {
            String nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.print("O nome nao pode ser vazio. Digite seu nome: ");
                continue;
            }

            try {
                server.registerClient(nome, client);
                return nome;
            } catch (ServerException e) {
                // Recusa vinda do servidor; falhas de conexao seguem para o main.
                System.out.println(e.getCause().getMessage());
                System.out.print("Digite outro nome: ");
            }
        }
    }
}
