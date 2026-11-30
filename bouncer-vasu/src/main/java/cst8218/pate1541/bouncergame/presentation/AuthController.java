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

    public String getUsername() {
        return FacesContext.getCurrentInstance().getExternalContext().getRemoteUser();
    }

    public boolean isLoggedIn() {
        return getUsername() != null;
    }

    public String logout() throws ServletException {
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        ((HttpServletRequest) externalContext.getRequest()).logout();
        externalContext.invalidateSession();
        return "/index?faces-redirect=true";
    }
}
