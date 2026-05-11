package webservices;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;
import java.util.List;

@Path("/unites")
public class UniteEnseignementResource {
    private UniteEnseignementBusiness uniteEnseignementBusiness = new UniteEnseignementBusiness();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllUnites() {
        List<UniteEnseignement> unites = uniteEnseignementBusiness.getListeUE();
        return Response.ok(unites).build();
    }

    @GET
    @Path("/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUniteByCode(@PathParam("code") int code) {
        UniteEnseignement unite = uniteEnseignementBusiness.getUEByCode(code);
        if (unite != null) {
            return Response.ok(unite).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Unite not found").build();
        }
    }

    @GET
    @Path("/domaine/{domaine}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUnitesByDomaine(@PathParam("domaine") String domaine) {
        List<UniteEnseignement> unites = uniteEnseignementBusiness.getUEByDomaine(domaine);
        return Response.ok(unites).build();
    }

    @GET
    @Path("/semestre/{semestre}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUnitesBySemestre(@PathParam("semestre") int semestre) {
        List<UniteEnseignement> unites = uniteEnseignementBusiness.getUEBySemestre(semestre);
        return Response.ok(unites).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addUnite(UniteEnseignement unite) {
        if (uniteEnseignementBusiness.addUniteEnseignement(unite)) {
            return Response.status(Response.Status.CREATED).entity(unite).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Failed to add unite").build();
        }
    }

    @PUT
    @Path("/{code}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateUnite(@PathParam("code") int code, UniteEnseignement updatedUnite) {
        if (uniteEnseignementBusiness.updateUniteEnseignement(code, updatedUnite)) {
            return Response.ok(updatedUnite).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Unite not found").build();
        }
    }

    @DELETE
    @Path("/{code}")
    public Response deleteUnite(@PathParam("code") int code) {
        if (uniteEnseignementBusiness.deleteUniteEnseignement(code)) {
            return Response.ok("Unite deleted successfully").build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Unite not found").build();
        }
    }
}