package cst8218.pate1541.bouncergame.presentation;
import cst8218.pate1541.bouncergame.business.BouncerFacade;
import cst8218.pate1541.bouncergame.entity.Bouncer;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("bouncerController")
@SessionScoped
public class BouncerController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private BouncerFacade bouncerFacade;

    private Bouncer current;
    private List<Bouncer> items;

    public Bouncer getCurrent() {
        return current;
    }

    public void setCurrent(Bouncer current) {
        this.current = current;
    }

    public List<Bouncer> getItems() {

        items = bouncerFacade.findAll();
        return items;
    }

    public String prepareCreate() {
        current = new Bouncer();
        current.setX(0);
        current.setY(0);
        current.setySpeed(0);
        current.setSize(Bouncer.INITIAL_SIZE);
        return "Create";
    }

    public String create() {
        bouncerFacade.create(current);
        current = null;
        items = null;

        return "List?faces-redirect=true";
    }

    public String prepareEdit(Bouncer bouncer) {
        current = bouncer;
        return "Edit";
    }

    public String update() {
        bouncerFacade.edit(current);
        current = null;
        items = null;

        return "List?faces-redirect=true";
    }

    public String prepareView(Bouncer bouncer) {
        current = bouncer;
        return "View";
    }

    public String delete(Bouncer bouncer) {
        bouncerFacade.remove(bouncer);
        items = null;

        return "List?faces-redirect=true";
    }

}
