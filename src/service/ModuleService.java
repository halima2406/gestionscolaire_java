package service;

import java.util.ArrayList;
import entity.Module; 

public class ModuleService {

    private static ArrayList<Module> modules = new ArrayList<>();

    public static ArrayList<Module> listerModules() {
        return modules;
    }

    public static boolean ajouterModule(Module module) {
        if (module != null && !modules.contains(module)) {
            modules.add(module);
            return true;
        }
        return false;
    }

    public static Module trouverModuleParId(int id) {
        for (int i=0;i<modules.size();i++) {
            if (modules.get(i).getIdModule() == id) {
                return modules.get(i);
            }
        }
        return null;
    }

    public static Module trouverModuleParLibelle(String libelle) {
        for (int i=0;i<modules.size();i++) {
            if (modules.get(i).getLibelle().equalsIgnoreCase(libelle)) {
                return modules.get(i);
            }
        }
        return null;
    }

    public static boolean moduleExiste(String libelle) {
        return trouverModuleParLibelle(libelle) != null;
    }
    
}
