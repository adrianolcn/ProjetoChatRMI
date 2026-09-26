package org.example;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Main {

    private static final int RMI_PORT = 1094;
    private static final String SERVICE_NAME = "ChatServer";

    public static void main(String[] args) {
        try {
            ChatServerInterface server = new ChatServerImpl();
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            registry.rebind(SERVICE_NAME, server);

            System.out.println("Servidor de chat iniciado na porta " + RMI_PORT + ".");
            System.out.println("Servico registrado como '" + SERVICE_NAME + "'.");
            System.out.println("Aguardando clientes...");
        } catch (Exception e) {
            System.err.println("Erro ao iniciar o servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
