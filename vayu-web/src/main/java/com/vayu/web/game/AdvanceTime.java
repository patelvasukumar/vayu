package com.vayu.web.game;

import com.vayu.web.business.BouncerFacade;
import com.vayu.web.entity.Bouncer;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import java.util.List;

@Singleton
@Startup
public class AdvanceTime {

    @EJB
    private BouncerFacade bouncerFacade;

    @Schedule(
        hour = "*",
        minute = "*",
        second = "*",
        persistent = false
    )
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public void simulateTimeStep() {

        try {
            List<Bouncer> bouncers = bouncerFacade.findAll();

            for (Bouncer bouncer : bouncers) {
                bouncer.timeStep();

                bouncerFacade.edit(bouncer);
            }
        } catch (EJBException e) {
            System.out.println("Database is not ready. Trying again in one second.");
        }

    }

}
