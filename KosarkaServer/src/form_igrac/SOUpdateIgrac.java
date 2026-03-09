/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package form_igrac;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Igrac;
import domain.Liga;
import java.util.ArrayList;

import so.AbstractSO;

/**
 *
 * @author Hp
 */
public class SOUpdateIgrac extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Igrac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Igrac!");
        }

        Igrac izmenjeniIgrac = (Igrac) ado;

        ArrayList<Igrac> igraci = (ArrayList<Igrac>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Igrac igrac : igraci) {
            if (!igrac.getIgracID().equals(izmenjeniIgrac .getIgracID())) {
                if (igrac.getIme().equals(izmenjeniIgrac.getIme()) && igrac.getPrezime().equals(izmenjeniIgrac.getPrezime()) ) {
                    throw new Exception("Igrac sa tim imenom i prezimenom vec postoji!");
                }
            }
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
