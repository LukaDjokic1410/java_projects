/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import domain.Drzava;
import domain.Igrac;
import domain.Liga;
import domain.Statisticar;
import domain.StavkaTima;
import domain.Tim;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import session.Session;
import transfer.Request;
import transfer.Response;
import transfer.util.ResponseStatus;
import transfer.util.Operation;

/**
 *
 * @author Hp
 */
public class ClientController {

    private static ClientController instance;

    private ClientController() {
    }

    public static ClientController getInstance() {
        if (instance == null) {
            instance = new ClientController();
        }
        return instance;
    }
    
    

    public Statisticar login(Statisticar statisticar) throws Exception {
        return (Statisticar) sendRequest(Operation.LOGIN, statisticar);
    }

    public void logout(Statisticar ulogovani) throws Exception {
        sendRequest(Operation.LOGOUT, ulogovani);
    }

    public void addIgrac(Igrac igrac) throws Exception {
        sendRequest(Operation.ADD_IGRAC, igrac);
    }
    public void addLiga(Liga liga) throws Exception {
        sendRequest(Operation.ADD_LIGA, liga);
    }

    public void addTim(Tim tim) throws Exception {
        sendRequest(Operation.ADD_TIM, tim);
    }

    public void deleteIgrac(Igrac igrac) throws Exception {
        sendRequest(Operation.DELETE_IGRAC, igrac);
    }

    public void deleteLiga(Liga liga) throws Exception {
        sendRequest(Operation.DELETE_LIGA, liga);
    }

    public void deleteTim(Tim tim) throws Exception {
        sendRequest(Operation.DELETE_TIM, tim);
    }
    
    public void updateIgrac(Igrac igrac) throws Exception {
        sendRequest(Operation.UPDATE_IGRAC, igrac);
    }

    public void updateLiga(Liga liga) throws Exception {
        sendRequest(Operation.UPDATE_LIGA, liga);
    }

    public void updateTim(Tim tim) throws Exception {
        sendRequest(Operation.UPDATE_TIM, tim);
    }
    
    public ArrayList<Igrac> getAllIgrac() throws Exception {
        return (ArrayList<Igrac>) sendRequest(Operation.GET_ALL_IGRAC, null);
    }

    public ArrayList<Liga> getAllLiga() throws Exception {
        return (ArrayList<Liga>) sendRequest(Operation.GET_ALL_LIGA, null);
    }

    public ArrayList<Tim> getAllTim(Liga liga) throws Exception {
        return (ArrayList<Tim>) sendRequest(Operation.GET_ALL_TIM, liga);
    }

    public ArrayList<Drzava> getAllDrzava() throws Exception {
        return (ArrayList<Drzava>) sendRequest(Operation.GET_ALL_DRZAVA, null);
    }

    public ArrayList<StavkaTima> getAllStavkaTima(Igrac igrac) throws Exception {
        return (ArrayList<StavkaTima>) sendRequest(Operation.GET_ALL_STAVKA_TIMA, igrac);
    }

    private Object sendRequest(int operation, Object data) throws Exception {
        Request request = new Request(operation, data);

        ObjectOutputStream out = new ObjectOutputStream(Session.getInstance().getSocket().getOutputStream());
        out.writeObject(request);

        ObjectInputStream in = new ObjectInputStream(Session.getInstance().getSocket().getInputStream());
        Response response = (Response) in.readObject();

        if (response.getResponseStatus().equals(ResponseStatus.Error)) {
            throw response.getException();
        } else {
            return response.getData();
        }

    }

}
