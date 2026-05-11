package webservices;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import entities.Module;
import metiers.ModuleBusiness;
import java.util.List;

@Path("/modules")
public class ModuleResource {
    private ModuleBusiness moduleBusiness = new ModuleBusiness();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllModules() {
        List<Module> modules = moduleBusiness.getAllModules();
        return Response.ok(modules).build();
    }

    @GET
    @Path("/{matricule}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModuleByMatricule(@PathParam("matricule") String matricule) {
        Module module = moduleBusiness.getModuleByMatricule(matricule);
        if (module != null) {
            return Response.ok(module).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).entity("Module not found").build();
        }
    }

    @GET
    @Path("/type/{type}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModulesByType(@PathParam("type") String type) {
        // Assume mapping logic here
        return Response.ok(moduleBusiness.getModulesByType(entities.Module.TypeModule.valueOf(type))).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addModule(Module module) {
        // Business logic to insert
        return Response.status(Response.Status.CREATED).entity(module).build();
    }

    @PUT
    @Path("/{matricule}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateModule(@PathParam("matricule") String matricule, Module updated) {
        // Business logic to update
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{matricule}")
    public Response deleteModule(@PathParam("matricule") String matricule) {
        // Business logic to delete
        return Response.ok("Module deleted successfully").build();
    }
}