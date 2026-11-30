package cst8218.pate1541.bouncergame.presentation;

import cst8218.pate1541.bouncergame.business.AppUserFacade;
import cst8218.pate1541.bouncergame.entity.AppUser;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("appUserController")
@SessionScoped
public class AppUserController implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final List<String> GROUPS = List.of(
            AppUser.ADMIN_GROUP, AppUser.JSF_GROUP, AppUser.API_GROUP, AppUser.GUEST_GROUP);

    @EJB
    private AppUserFacade appUserFacade;

    private AppUser current;

    public AppUser getCurrent() {
        return current;
    }

    public void setCurrent(AppUser current) {
        this.current = current;
    }

    public List<AppUser> getItems() {
        return appUserFacade.findAll();
    }

    public List<String> getGroups() {
        return GROUPS;
    }

    public String prepareCreate() {
        current = new AppUser();
        current.setGroupname(AppUser.GUEST_GROUP);
        return "Create";
    }

    public String create() {
        if (appUserFacade.findByUserid(current.getUserid()) != null) {
            addMessage(FacesMessage.SEVERITY_ERROR, "AppUserExists", false);
            return null;
        }
        appUserFacade.create(current);
        current = null;
        addMessage(FacesMessage.SEVERITY_INFO, "AppUserCreated", true);
        return "List?faces-redirect=true";
    }

    public String prepareView(AppUser user) {
        current = appUserFacade.find(user.getId());
        return "View";
    }

    public String prepareEdit(AppUser user) {
        current = appUserFacade.find(user.getId());
        return "Edit";
    }

    public String update() {
        AppUser sameUserid = appUserFacade.findByUserid(current.getUserid());
        if (sameUserid != null && !sameUserid.getId().equals(current.getId())) {
            addMessage(FacesMessage.SEVERITY_ERROR, "AppUserExists", false);
            return null;
        }
        appUserFacade.edit(current);
        current = null;
        addMessage(FacesMessage.SEVERITY_INFO, "AppUserUpdated", true);
        return "List?faces-redirect=true";
    }

    public String delete(AppUser user) {
        String signedIn = FacesContext.getCurrentInstance().getExternalContext().getRemoteUser();
        if (user.getUserid().equals(signedIn)) {
            addMessage(FacesMessage.SEVERITY_ERROR, "AppUserDeleteSelf", false);
            return null;
        }
        appUserFacade.remove(user);
        addMessage(FacesMessage.SEVERITY_INFO, "AppUserDeleted", true);
        return "List?faces-redirect=true";
    }

    private void addMessage(FacesMessage.Severity severity, String key, boolean keepAfterRedirect) {
        FacesContext context = FacesContext.getCurrentInstance();
        String text = context.getApplication().getResourceBundle(context, "bundle").getString(key);
        context.addMessage(null, new FacesMessage(severity, text, text));
        if (keepAfterRedirect) {
            context.getExternalContext().getFlash().setKeepMessages(true);
        }
    }
}
