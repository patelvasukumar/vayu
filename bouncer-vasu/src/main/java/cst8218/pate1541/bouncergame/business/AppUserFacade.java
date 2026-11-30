package cst8218.pate1541.bouncergame.business;

import cst8218.pate1541.bouncergame.entity.AppUser;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class AppUserFacade extends AbstractFacade<AppUser> {

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    public AppUserFacade() {
        super(AppUser.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AppUser findByUserid(String userid) {
        List<AppUser> matches = em.createNamedQuery("AppUser.findByUserid", AppUser.class)
                .setParameter("userid", userid)
                .getResultList();
        return matches.isEmpty() ? null : matches.get(0);
    }
}
