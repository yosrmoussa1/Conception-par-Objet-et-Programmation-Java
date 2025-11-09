import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements  IGestion <Employe>, IRechercheAvancee <Employe>{

    private ArrayList<Employe> employes;

    public SocieteArrayList() {
        employes = new ArrayList<>();
    }
    @Override
    public void ajouterEmploye(Employe employe) {
        if(employes.add(employe)){
            System.out.println("Employe enregistre avec succes");
        }
        else{
            System.out.println("Enregistrement Echoue");
        }

    }

    @Override
    public boolean rechercherEmploye(String nom) {

        for (Employe e : employes) {
            if (e.getNom().equals(nom)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public boolean rechercherEmploye(Employe employe) {
        return employes.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        if(employes.remove(employe)){
            System.out.println("Employe supprime avec succes");
        }
        else{
            System.out.println("Suppression Echoue");
        }
    }

    @Override
    public void displayEmploye() {
        for(Employe e : employes) {
            System.out.println(e);
        }

    }
    @Override
    public void trierEmployeParId() {
        Collections.sort(employes);
    }
    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(employes, new Comparator<Employe>() {
            public int compare(Employe o1, Employe o2) {

                int compDept = o1.getNomDepartement().compareTo(o2.getNomDepartement());
                if (compDept != 0) {
                    return compDept;
                }


                int compGrade = Integer.compare(o1.getGrade(), o2.getGrade());
                if (compGrade != 0) {
                    return compGrade;
                }
                return o1.getNom().compareTo(o2.getNom());
            }
        });


    }


    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> Resultat = new ArrayList<>();
        for (Employe e : employes) {
            if (e.getNomDepartement().equals(nomDepartement)) {
                Resultat.add(e);
            }
        }
        return Resultat;
    }
}
