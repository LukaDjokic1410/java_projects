/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;
import domain.Liga;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Hp
 */
public class TableModelLige extends AbstractTableModel implements Runnable {

    private ArrayList<Liga> lista;
    private String[] kolone = {"ID", "Naziv", "Drzava"};
    private String parametar = "";

    public TableModelLige() {
        try {
            lista = ClientController.getInstance().getAllLiga();
        } catch (Exception ex) {
            Logger.getLogger(TableModelLige.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int i) {
        return kolone[i];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Liga l = lista.get(row);

        switch (column) {
            case 0:
                return l.getLigaID();
            case 1:
                return l.getNaziv();
            case 2:
                return l.getDrzava();

            default:
                return null;
        }
    }

    public Liga getSelectedLiga(int row) {
        return lista.get(row);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(10000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(TableModelLige.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar) {
        this.parametar = parametar;
        refreshTable();
    }

    public void refreshTable() {
        try {
            lista = ClientController.getInstance().getAllLiga();
            if (!parametar.equals("")) {
                ArrayList<Liga> novaLista = new ArrayList<>();
                for (Liga l : lista) {
                    if (l.getNaziv().toLowerCase().contains(parametar.toLowerCase())) {
                        novaLista.add(l);
                    }
                }
                lista = novaLista;
            }

            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
