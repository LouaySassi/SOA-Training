package graphql;

import com.coxautodev.graphql.tools.GraphQLRootResolver;
import entities.Module;
import entities.UniteEnseignement;
import business.ModuleBusiness;
import business.UniteEnseignementBusiness;

import java.util.List;

public class QueryResolver implements GraphQLRootResolver {
    private ModuleBusiness moduleBusiness;
    private UniteEnseignementBusiness uniteEnseignementBusiness;
    
    public QueryResolver() {
        this.moduleBusiness = new ModuleBusiness();
        this.uniteEnseignementBusiness = new UniteEnseignementBusiness();
    }

    public List<Module> allModules() { return moduleBusiness.getAllModules(); }
    public Module moduleByMatricule(String matricule) { return moduleBusiness.getModuleByMatricule(matricule); }
    public List<Module> modulesByType(String type) { 
        entities.Module.TypeModule typeModule = entities.Module.TypeModule.valueOf(type.toUpperCase()); 
        return moduleBusiness.getModulesByType(typeModule); 
    }
    public List<UniteEnseignement> allUEs() { return uniteEnseignementBusiness.getListeUE(); }
    public UniteEnseignement getUEByCode(int code) { return uniteEnseignementBusiness.getUEByCode(code); }
    public List<UniteEnseignement> getUEByDomaine(String domaine) { return uniteEnseignementBusiness.getUEByDomaine(domaine); }
    public List<UniteEnseignement> getUEBySemestre(int semestre) { return uniteEnseignementBusiness.getUEBySemestre(semestre); }
}
