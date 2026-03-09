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
public class SOAddIgrac extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Igrac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Igrac!");
        }

        Igrac noviIgrac = (Igrac) ado;

        ArrayList<Igrac> igraci = (ArrayList<Igrac>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Igrac igrac : igraci) {
            if (igrac.getIme().equals(noviIgrac.getIme()) && igrac.getPrezime().equals(noviIgrac.getPrezime())) {
                throw new Exception("Igrac sa tim imenom i prezimenom vec postoji!");
            }
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().insert(ado);
    }

}
