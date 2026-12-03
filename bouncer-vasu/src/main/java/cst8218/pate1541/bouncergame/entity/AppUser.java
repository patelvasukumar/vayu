/*
 * AppUser.java
 * Entity class for a user account stored in the APPUSER table.
 * It keeps the user id, the hashed password and the group of the user.
 */

package cst8218.pate1541.bouncergame.entity;

import jakarta.enterprise.inject.spi.CDI;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.HashMap;

@Entity
@Table(name = "APPUSER")
@Access(AccessType.FIELD)
@NamedQuery(name = "AppUser.findByUserid", query = "SELECT a FROM AppUser a WHERE a.userid = :userid")
public class AppUser implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String ADMIN_GROUP = "AdmGroup";
    public static final String JSF_GROUP = "JSFGroup";
    public static final String API_GROUP = "APIGroup";
    public static final String GUEST_GROUP = "GuestGroup";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "USERID", unique = true, nullable = false, length = 50)
    private String userid;

    @Column(name = "PASSWORD_ENTRY", length = 255)
    private String passwordEntry;

    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "GROUPNAME", nullable = false, length = 50)
    private String groupname;

    /**
     * Returns the id of the user.
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the id of the user.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the user id used to sign in.
     */
    public String getUserid() {
        return userid;
    }

    /**
     * Sets the user id used to sign in.
     */
    public void setUserid(String userid) {
        this.userid = userid;
    }

    /**
     * Returns an empty value so the password is never shown on a page.
     */
    public String getPassword() {
        return "";
    }

    /**
     * Hashes the new password and saves the hash. An empty password keeps the old one.
     */
    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            return;
        }
        Pbkdf2PasswordHash passwordHash = CDI.current().select(Pbkdf2PasswordHash.class).get();
        passwordHash.initialize(new HashMap<>());
        passwordEntry = passwordHash.generate(password.toCharArray());
    }

    /**
     * Returns true if the user already has a saved password.
     */
    public boolean isPasswordSet() {
        return passwordEntry != null && !passwordEntry.isEmpty();
    }

    /**
     * Returns the group of the user.
     */
    public String getGroupname() {
        return groupname;
    }

    /**
     * Sets the group of the user.
     */
    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    /**
     * Returns a hash code based on the id.
     */
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    /**
     * Returns true if both objects are users with the same id.
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof AppUser)) {
            return false;
        }
        AppUser other = (AppUser) object;
        if (this.id == null || other.id == null) {
            return this == other;
        }
        return this.id.equals(other.id);
    }

    /**
     * Returns the user as text.
     */
    @Override
    public String toString() {
        return "cst8218.pate1541.bouncergame.entity.AppUser[ id=" + id + " ]";
    }
}
