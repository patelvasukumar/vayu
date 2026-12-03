/*
 * BouncerFacadeREST.java
 * RESTful resource for bouncers at the path resources/bouncers.
 * Only users in APIGroup or AdmGroup can use it.
 */

package cst8218.pate1541.bouncergame.rest;
import cst8218.pate1541.bouncergame.business.BouncerFacade;
import cst8218.pate1541.bouncergame.entity.Bouncer;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import java.net.URI;
import jakarta.validation.Valid;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.core.Response.Status;

@RolesAllowed({"APIGroup", "AdmGroup"})
@Stateless
@Path("bouncers")
public class BouncerFacadeREST {

    @EJB
    private BouncerFacade bouncerFacade;

    /**
     * Returns all bouncers.
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() {
        return Response.ok(bouncerFacade.findAll()).build();
    }

    /**
     * Returns one bouncer by its id, or 404 if it does not exist.
     */
    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response find(@PathParam("id") Long id) {
        Bouncer bouncer = bouncerFacade.find(id);

        if (bouncer == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(bouncer).build();
    }

    /**
     * Returns the number of bouncers as plain text.
     */
    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public Response countREST() {

        return Response.ok(String.valueOf(bouncerFacade.count()),MediaType.TEXT_PLAIN).build();

    }

/**
 * Creates a new bouncer from the request body.
 * Missing values get default values. The request must not contain an id.
 */
@POST
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response create(@Valid Bouncer entity, @Context UriInfo uriInfo) {

    if (entity == null) {
        return Response.status(Response.Status.BAD_REQUEST).entity("A post must contain body").build();
    }

    if (entity.getId() != null) {
        return Response.status(Response.Status.BAD_REQUEST).entity("A post method does not need id").build();
    }

    if (entity.getX() == null) {
        entity.setX(0);
    }

    if (entity.getY() == null) {
        entity.setY(0);
    }

    if (entity.getySpeed() == null) {
        entity.setySpeed(0);
    }

    if (entity.getSize() == null) {
        entity.setSize(Bouncer.INITIAL_SIZE);
    }

    bouncerFacade.create(entity);

    URI location = uriInfo.getAbsolutePathBuilder().path(entity.getId().toString()).build();

    return Response.created(location).entity(entity).build();

}

/**
 * Updates only the values that are sent for the bouncer with the given id.
 */
@PATCH
@Path("{id}")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response patch(@PathParam("id") Long id,
                      @Valid Bouncer updates) {

    if (updates == null) {
        return Response.status(Response.Status.BAD_REQUEST).entity("an empty body").build();
    }

    Bouncer existing = bouncerFacade.find(id);

    if (existing == null) {
        return Response.status(Response.Status.NOT_FOUND).entity("404: bouncer not found").build();
    }

    if (updates.getId() != null
            && !updates.getId().equals(id)) {
        return Response.status(Response.Status.BAD_REQUEST).entity("ID conflict").build();
    }

    if (updates.getX() != null) {
        existing.setX(updates.getX());
    }

    if (updates.getY() != null) {
        existing.setY(updates.getY());
    }

    if (updates.getySpeed() != null) {
        existing.setySpeed(updates.getySpeed());
    }

    if (updates.getSize() != null) {
        existing.setSize(updates.getSize());
    }

    bouncerFacade.edit(existing);

    return Response.ok(existing).build();
}

/**
 * Rejects PUT on the whole list because it is not allowed.
 */
@PUT
public Response editAll(){

    return Response.status(Status.METHOD_NOT_ALLOWED).entity("PUT on root resource is not allowed.").build();

}

/**
 * Replaces all values of the bouncer with the given id.
 * Missing values are set back to their default values.
 */
@PUT
@Path("{id}")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response put(@PathParam("id") Long id, Bouncer replacement) {

    if (replacement == null) {
        return Response.status(Response.Status.BAD_REQUEST).entity("Reject an empty body").build();
    }

    Bouncer existing = bouncerFacade.find(id);

    if (existing == null) {
        return Response.status(Response.Status.NOT_FOUND).entity("404 : Bouncer not found").build();
    }

    if (replacement.getId() != null && !replacement.getId().equals(id)) {
        return Response.status(Response.Status.BAD_REQUEST).entity("ID conflict").build();
    }

    existing.setX(replacement.getX() == null ? 0 : replacement.getX());

    existing.setY(replacement.getY() == null ? 0 : replacement.getY());

    existing.setySpeed(replacement.getySpeed() == null ? 0 : replacement.getySpeed());

    existing.setSize(replacement.getSize() == null ? Bouncer.INITIAL_SIZE : replacement.getSize());

    bouncerFacade.edit(existing);

    return Response.ok(existing).build();
}

/**
 * Deletes the bouncer with the given id.
 */
@DELETE
@Path("{id}")
public Response delete(@PathParam("id") Long id) {

    Bouncer bouncer = bouncerFacade.find(id);

    if (bouncer == null) {
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    bouncerFacade.remove(bouncer);

    return Response.noContent().build();

}

}
