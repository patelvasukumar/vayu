package com.vayu.web.game;
import com.vayu.web.business.BouncerFacade;
import com.vayu.web.entity.Bouncer;
import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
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

    public void simulateTimeStep() {

        List<Bouncer> bouncers = bouncerFacade.findAll();

        for (Bouncer bouncer : bouncers) {
            bouncer.timeStep();

            bouncerFacade.edit(bouncer);
        }

    }

}
