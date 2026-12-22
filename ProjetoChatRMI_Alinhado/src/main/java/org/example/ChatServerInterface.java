package org.example;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ChatServerInterface extends Remote {
    void registerClient(String username, ChatClientInterface client) throws RemoteException;
    void unregisterClient(String username) throws RemoteException;
    void sendMessage(String sender, String message) throws RemoteException;
    List<String> listClients() throws RemoteException;
}
