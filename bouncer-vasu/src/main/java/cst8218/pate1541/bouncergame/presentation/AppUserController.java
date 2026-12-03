/*
 * AppUserController.java
 * Controller for the user administration pages.
 * It lists, creates, shows, edits and deletes user accounts.
 */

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

    /**
     * Returns the user that is being created, shown or edited.
     */
    public AppUser getCurrent() {
        return current;
    }

    /**
     * Sets the user that is being created, shown or edited.
     */
    public void setCurrent(AppUser current) {
        this.current = current;
    }

    /**
     * Returns all users for the list page.
     */
    public List<AppUser> getItems() {
        return appUserFacade.findAll();
    }

    /**
     * Returns the groups a user can be put in.
     */
    public List<String> getGroups() {
        return GROUPS;
    }

    /**
     * Starts a new user in GuestGroup and opens the create page.
     */
    public String prepareCreate() {
        current = new AppUser();
        current.setGroupname(AppUser.GUEST_GROUP);
        return "Create";
    }

    /**
     * Saves the new user if the user id is not taken yet.
     */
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

    /**
     * Loads the chosen user and opens the view page.
     */
    public String prepareView(AppUser user) {
        current = appUserFacade.find(user.getId());
        return "View";
    }

    /**
     * Loads the chosen user and opens the edit page.
     */
    public String prepareEdit(AppUser user) {
        current = appUserFacade.find(user.getId());
        return "Edit";
    }

    /**
     * Saves the changes to the user if the user id is not taken by another user.
     */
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

    /**
     * Deletes the chosen user. A user cannot delete their own account.
     */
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

    /**
     * Shows a translated message on the page.
     */
    private void addMessage(FacesMessage.Severity severity, String key, boolean keepAfterRedirect) {
        FacesContext context = FacesContext.getCurrentInstance();
        String text = context.getApplication().getResourceBundle(context, "bundle").getString(key);
        context.addMessage(null, new FacesMessage(severity, text, text));
        if (keepAfterRedirect) {
            context.getExternalContext().getFlash().setKeepMessages(true);
        }
    }
}
