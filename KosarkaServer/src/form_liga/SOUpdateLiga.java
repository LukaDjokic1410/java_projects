/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package form_liga;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Liga;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Hp
 */
public class SOUpdateLiga extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Liga)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Liga!");
        }

        Liga izmenjenaLiga = (Liga) ado;

        ArrayList<Liga> lige = (ArrayList<Liga>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Liga liga : lige) {
            if (!liga.getLigaID().equals(izmenjenaLiga.getLigaID())) {
                if (liga.getNaziv().equals(izmenjenaLiga.getNaziv())) {
                    throw new Exception("Liga sa tim nazivom vec postoji!");
                }
            }
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
