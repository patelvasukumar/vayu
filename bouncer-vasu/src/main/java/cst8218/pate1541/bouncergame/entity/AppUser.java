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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getPassword() {
        return "";
    }

    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            return;
        }
        Pbkdf2PasswordHash passwordHash = CDI.current().select(Pbkdf2PasswordHash.class).get();
        passwordHash.initialize(new HashMap<>());
        passwordEntry = passwordHash.generate(password.toCharArray());
    }

    public boolean isPasswordSet() {
        return passwordEntry != null && !passwordEntry.isEmpty();
    }

    public String getGroupname() {
        return groupname;
    }

    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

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

    @Override
    public String toString() {
        return "cst8218.pate1541.bouncergame.entity.AppUser[ id=" + id + " ]";
    }
}
