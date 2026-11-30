package cst8218.pate1541.bouncergame.game;
import cst8218.pate1541.bouncergame.business.BouncerFacade;
import cst8218.pate1541.bouncergame.entity.Bouncer;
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
