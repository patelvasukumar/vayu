/*
 * JakartaRestConfiguration.java
 * Sets the base path of the RESTful API and sets up security for the application.
 * Users sign in with basic authentication and are checked against the APPUSER table.
 */

package cst8218.pate1541.bouncer.vasu;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.BasicAuthenticationMechanismDefinition;
/*import jakarta.security.enterprise.authentication.mechanism.http.FormAuthenticationMechanismDefinition;*/
/*import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;*/
import jakarta.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationScoped
@BasicAuthenticationMechanismDefinition(realmName = "bouncer")
/*@FormAuthenticationMechanismDefinition(loginToContinue = @LoginToContinue(loginPage = "/login.xhtml",errorPage = "/loginError.xhtml"))*/
@DatabaseIdentityStoreDefinition(
        dataSourceLookup = "java:comp/DefaultDataSource",
        callerQuery = "SELECT PASSWORD_ENTRY FROM APPUSER WHERE USERID = ?",
        groupsQuery = "SELECT GROUPNAME FROM APPUSER WHERE USERID = ?",
        hashAlgorithm = Pbkdf2PasswordHash.class
)
@ApplicationPath("resources")
public class JakartaRestConfiguration extends Application {

}
