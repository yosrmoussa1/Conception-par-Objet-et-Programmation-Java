import java.util.*;

public class AffectationHashMap {
    private Map<Employe, Departement> affectation;

    public AffectationHashMap() {

        affectation = new HashMap<>();
    }
    public void ajouterEmployeDepartement(Employe e, Departement d){
        if (affectation.containsKey(e)) {
            System.out.println("Employé déjà affecté à un département ");
        } else {
            affectation.put(e,d);
        }
    }
    public void afficherEmployesEtDepartements(){
        for(Map.Entry<Employe, Departement> e: affectation.entrySet()){
            System.out.println(e.getKey()+" -> "+e.getValue());

        }
    }
    public void supprimerEmploye(Employe e){

        affectation.remove(e);
    }
    public void supprimerEmployeEtDepartement(Employe e, Departement d){
        if(affectation.containsKey(e) && affectation.get(e).equals(d)){
            affectation.remove(e);
        }else {
            System.out.println("Cette affectation n'existe pas ");
        }

    }
    public void afficherEmployes(){
        Set<Employe> employe = affectation.keySet();
        System.out.println(employe);
    }
    public void afficherDepartements(){
        Collection<Departement> departements = affectation.values();
        System.out.println(departements);
    }
    public boolean rechercherEmploye(Employe e){

        return affectation.containsKey(e);
    }
    public boolean rechercherDepartement(Departement d){

        return affectation.containsValue(d);
    }
    public TreeMap<Employe, Departement> trierMap(){
        TreeMap<Employe, Departement> affectationtrie = new TreeMap<>();
        affectationtrie.putAll(affectation);
        return affectationtrie;

    }

}
