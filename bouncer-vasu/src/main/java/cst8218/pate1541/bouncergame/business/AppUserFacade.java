/*
 * AppUserFacade.java
 * Business class that saves, finds and deletes user accounts in the database.
 */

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

    /**
     * Creates the facade for the AppUser entity.
     */
    public AppUserFacade() {
        super(AppUser.class);
    }

    /**
     * Returns the entity manager used to reach the database.
     */
    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    /**
     * Finds a user by the user id. Returns null if no user is found.
     */
    public AppUser findByUserid(String userid) {
        List<AppUser> matches = em.createNamedQuery("AppUser.findByUserid", AppUser.class)
                .setParameter("userid", userid)
                .getResultList();
        return matches.isEmpty() ? null : matches.get(0);
    }
}
