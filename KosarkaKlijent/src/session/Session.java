/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package session;

import domain.Statisticar;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Hp
 */
public class Session {

    private static Session instance;
    private Socket socket;
    private Statisticar ulogovani;

    private Session() {
        try {
            socket = new Socket("localhost", 9000);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setUlogovani(Statisticar ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Statisticar getUlogovani() {
        return ulogovani;
    }

}
