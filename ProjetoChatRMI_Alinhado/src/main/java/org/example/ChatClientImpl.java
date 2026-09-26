package org.example;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ChatClientImpl extends UnicastRemoteObject implements ChatClientInterface {

    public ChatClientImpl() throws RemoteException {
        super();
    }

    @Override
    public void receiveMessage(String sender, String message) throws RemoteException {
        System.out.println("[" + sender + "] " + message);
    }
}
