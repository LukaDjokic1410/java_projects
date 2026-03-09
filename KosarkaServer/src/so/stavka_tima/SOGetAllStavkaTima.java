/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.stavka_tima;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.StavkaTima;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Hp
 */
public class SOGetAllStavkaTima extends AbstractSO {

    private ArrayList<StavkaTima> lista;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof StavkaTima)) {
            throw new Exception("Prosledjeni objekat nije instanca klase StavkaTima!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        ArrayList<AbstractDomainObject> stavkeTima = DBBroker.getInstance().select(ado);
        lista = (ArrayList<StavkaTima>) (ArrayList<?>) stavkeTima;
    }

    public ArrayList<StavkaTima> getLista() {
        return lista;
    }

}
