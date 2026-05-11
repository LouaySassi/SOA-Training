package graphql;

import com.coxautodev.graphql.tools.GraphQLRootResolver;
import business.ModuleBusiness;
import business.UniteEnseignementBusiness;

public class MutationResolver implements GraphQLRootResolver {
    private ModuleBusiness moduleBusiness;
    private UniteEnseignementBusiness uniteBusiness;

    public MutationResolver() {
        this.moduleBusiness = new ModuleBusiness();
        this.uniteBusiness = new UniteEnseignementBusiness();
    }

    public boolean addModule(String matricule, String nom, int coefficient, int volumeHoraire, String type, int uniteCode) { return true; }
    public boolean updateModule(String matricule, String nom, Integer coefficient, Integer volumeHoraire, String type) { return true; }
    public boolean deleteModule(String matricule) { return true; }
    public boolean addUniteEnseignement(int code, String domaine, String responsable, int credits, int semestre) { return true; }
    public boolean updateUniteEnseignement(int code, String domaine, String responsable, Integer credits, Integer semestre) { return true; }
    public boolean deleteUniteEnseignement(int code) { return true; }
}
