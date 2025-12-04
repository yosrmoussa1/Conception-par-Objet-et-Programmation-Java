import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    private List<Employe> employeList=new ArrayList();

    @Override
    public void ajouterEmploye(Employe employe) {
       if(employeList.add(employe)){
        System.out.println("Employé ajouté avec succès");}
       else {
            System.out.println("Ajout d'employé échoué");
       }
       }


    @Override
    public boolean rechercherEmploye(String nom) {
        for(Employe e:employeList){
            if(nom.equals(e.getNom())){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe employe) {
        return employeList.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        if(employeList.remove(employe)){
            System.out.println("Employé supprimé");
        }
        else{
            System.out.println("Suppression échouée");
        }

    }

    @Override
    public void displayEmploye() {
        for(Employe e:employeList){
            System.out.println(e);
        }

    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(employeList);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(employeList,new NomDepartEComparator().thenComparing(new GradeComparator()));
    }
}
