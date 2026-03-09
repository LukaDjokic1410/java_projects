/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import controller.ClientController;
import domain.Igrac;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Hp
 */
public class TableModelIgraci extends AbstractTableModel implements Runnable{
    private ArrayList<Igrac> lista;
    private String[] kolone = {"ID", "Ime", "Prezime", "Visina"};
    private String parametar = "";

    public TableModelIgraci() {
        try {
            lista = ClientController.getInstance().getAllIgrac();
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
        Igrac i = lista.get(row);

        switch (column) {
            case 0:
                return i.getIgracID();
            case 1:
                return i.getIme();
            case 2:
                return i.getPrezime();
            case 3:
                return i.getVisina();

            default:
                return null;
        }
    }

    public Igrac getSelectedIgrac(int row) {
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
            lista = ClientController.getInstance().getAllIgrac();
            if (!parametar.equals("")) {
    ArrayList<Igrac> novaLista = new ArrayList<>();

    
    String[] pojmovi = parametar.toLowerCase().split("\\s+");

    for (Igrac i : lista) {
        boolean svePokrivene = true;

        for (String pojam : pojmovi) {
            boolean pokriven = 
                i.getIme().toLowerCase().contains(pojam) ||
                i.getPrezime().toLowerCase().contains(pojam) ||
                String.valueOf(i.getVisina()).toLowerCase().contains(pojam);

            if (!pokriven) {
                svePokrivene = false;
                break;
            }
        }

        if (svePokrivene) {
            novaLista.add(i);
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
