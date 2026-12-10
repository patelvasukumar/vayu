package com.vayu.web.business;
import com.vayu.web.entity.Bouncer;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class BouncerFacade extends AbstractFacade<Bouncer> {

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    public BouncerFacade() {
        super(Bouncer.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

}
