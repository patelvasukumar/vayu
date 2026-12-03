/*
 * AdminAccountInitializer.java
 * Creates a default admin account when the application starts with no users.
 */

package cst8218.pate1541.bouncergame.business;

import cst8218.pate1541.bouncergame.entity.AppUser;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

@Singleton
@Startup
public class AdminAccountInitializer {

    public static final String DEFAULT_ADMIN_USERID = "admin";
    public static final String DEFAULT_ADMIN_PASSWORD = "admin";

    @EJB
    private AppUserFacade appUserFacade;

    /**
     * Adds the admin user in AdmGroup if the APPUSER table is empty.
     */
    @PostConstruct
    public void createDefaultAdmin() {
        if (appUserFacade.count() > 0) {
            return;
        }
        AppUser admin = new AppUser();
        admin.setUserid(DEFAULT_ADMIN_USERID);
        admin.setPassword(DEFAULT_ADMIN_PASSWORD);
        admin.setGroupname(AppUser.ADMIN_GROUP);
        appUserFacade.create(admin);
    }
}
