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

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() {
        return Response.ok(bouncerFacade.findAll()).build();
    }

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

    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public Response countREST() {

        return Response.ok(String.valueOf(bouncerFacade.count()),MediaType.TEXT_PLAIN).build();

    }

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

@PUT
public Response editAll(){

    return Response.status(Status.METHOD_NOT_ALLOWED).entity("PUT on root resource is not allowed.").build();

}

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
