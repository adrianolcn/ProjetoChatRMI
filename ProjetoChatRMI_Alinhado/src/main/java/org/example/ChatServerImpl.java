package org.example;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ChatServerImpl extends UnicastRemoteObject implements ChatServerInterface {

    private static final String COMANDO_USUARIOS = "/usuarios";

    private final Map<String, ChatClientInterface> clients = new ConcurrentHashMap<>();

    public ChatServerImpl() throws RemoteException {
        super();
    }

    @Override
    public synchronized void registerClient(String username, ChatClientInterface client)
            throws RemoteException {
        if (clients.containsKey(username)) {
            throw new RemoteException(
                    "Nome de aluno '" + username + "' ja existe ou ja esta na sala");
        }

        clients.put(username, client);
        System.out.println("O " + username + " acessou a sala");
        sendMessage("ChatSD", username + " entrou na sala");
    }

    @Override
    public synchronized void unregisterClient(String username) throws RemoteException {
        if (clients.remove(username) != null) {
            System.out.println("Aluno " + username + " saiu da sala");
            sendMessage("ChatSD", username + " saiu da sala");
        }
    }

    @Override
    public void sendMessage(String sender, String message) throws RemoteException {
        if (message.trim().equalsIgnoreCase(COMANDO_USUARIOS)) {
            listarUsuarios(sender);
            return;
        }

        System.out.println("[" + sender + "] " + message);

        List<String> desconectados = new ArrayList<>();

        for (Map.Entry<String, ChatClientInterface> entry : clients.entrySet()) {
            try {
                entry.getValue().receiveMessage(sender, message);
            } catch (RemoteException e) {
                System.err.println(
                        "Erro ao enviar a mensagem para " + entry.getKey() + ". Removendo cliente");
                // So remove se o nome ainda for deste cliente: ele pode ter sido
                // liberado e reutilizado por outra pessoa durante o envio.
                if (clients.remove(entry.getKey(), entry.getValue())) {
                    desconectados.add(entry.getKey());
                }
            }
        }

        // Avisa so depois do laco, quando todos ja receberam a mensagem original.
        for (String username : desconectados) {
            sendMessage("ChatSD", username + " perdeu a conexao");
        }
    }

    /**
     * Responde so a quem pediu, pelo mesmo canal das mensagens. Assim a interface
     * remota continua igual a do esqueleto da disciplina.
     */
    private void listarUsuarios(String solicitante) throws RemoteException {
        ChatClientInterface client = clients.get(solicitante);
        if (client == null) {
            return;
        }

        List<String> usernames = new ArrayList<>(clients.keySet());
        usernames.sort(String.CASE_INSENSITIVE_ORDER);
        client.receiveMessage("ChatSD",
                "Na sala (" + usernames.size() + "): " + String.join(", ", usernames));
    }
}
