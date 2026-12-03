/*
 * LocaleBean.java
 * Remembers the language the user chose for the pages.
 * The supported languages are English, Hindi and Vietnamese.
 */

package cst8218.pate1541.bouncergame.presentation;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;

@Named("localeBean")
@SessionScoped
public class LocaleBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final List<String> SUPPORTED_LANGUAGES = List.of("en", "hi", "vi");

    private Locale locale;

    /**
     * Starts with the browser language if it is supported, otherwise English.
     */
    @PostConstruct
    public void init() {
        UIViewRoot viewRoot = FacesContext.getCurrentInstance().getViewRoot();
        Locale requested = viewRoot == null ? null : viewRoot.getLocale();
        if (requested != null && SUPPORTED_LANGUAGES.contains(requested.getLanguage())) {
            locale = Locale.forLanguageTag(requested.getLanguage());
        } else {
            locale = Locale.ENGLISH;
        }
    }

    /**
     * Returns the chosen locale.
     */
    public Locale getLocale() {
        return locale;
    }

    /**
     * Returns the code of the chosen language.
     */
    public String getLanguage() {
        return locale.getLanguage();
    }

    /**
     * Changes the language if it is supported.
     */
    public void setLanguage(String language) {
        if (language == null || !SUPPORTED_LANGUAGES.contains(language)) {
            return;
        }
        locale = Locale.forLanguageTag(language);
        UIViewRoot viewRoot = FacesContext.getCurrentInstance().getViewRoot();
        if (viewRoot != null) {
            viewRoot.setLocale(locale);
        }
    }
}
