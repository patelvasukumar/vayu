/*
 * AuthController.java
 * Gives the pages the name of the signed in user and lets the user log out.
 */

package cst8218.pate1541.bouncergame.presentation;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;

@Named("authController")
@RequestScoped
public class AuthController {

    /**
     * Returns the name of the signed in user, or null if no one is signed in.
     */
    public String getUsername() {
        return FacesContext.getCurrentInstance().getExternalContext().getRemoteUser();
    }

    /**
     * Returns true if a user is signed in.
     */
    public boolean isLoggedIn() {
        return getUsername() != null;
    }

    /**
     * Logs the user out, ends the session and goes back to the home page.
     */
    public String logout() throws ServletException {
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        ((HttpServletRequest) externalContext.getRequest()).logout();
        externalContext.invalidateSession();
        return "/index?faces-redirect=true";
    }
}
