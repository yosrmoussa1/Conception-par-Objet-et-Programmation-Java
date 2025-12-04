import java.util.Map;
import java.util.TreeMap;

public class main {
    public static void main(String[] args) {


        AffectationHashMap affectations = new AffectationHashMap();

        Departement d1 = new Departement(1, "Informatique", 30);
        Departement d2 = new Departement(2, "Finance", 20);
        Departement d3 = new Departement(3, "Marketing", 25);
        Departement d4 = new Departement(4, "Informatique", 15);
        Departement d5 = new Departement(5, "Informatique", 40);

        Employe e1 = new Employe(6, "Dridi", "Ali", "Informatique", 3);
        Employe e2 = new Employe(5,  "Maddouri", "Bechir", "RH", 2);
        Employe e3 = new Employe(3, "Bannani", "Chadli", "Informatique", 4);
        Employe e4 = new Employe(4, "Gabsi", "Sami", "RH", 1);
        Employe e5 = new Employe(1, "Cherif", "Dorra", "Informatique", 2);
        Employe e6 = new Employe(2, "Trabelsi", "Mohamed", "Informatique", 4);


        affectations.ajouterEmployeDepartement(e1, d1);
        affectations.ajouterEmployeDepartement(e2, d2);
        affectations.ajouterEmployeDepartement(e3, d3);
        affectations.ajouterEmployeDepartement(e4, d1);
        affectations.ajouterEmployeDepartement(e1, d4);


        affectations.afficherEmployesEtDepartements();


        System.out.println(" Liste des employés:");
        affectations.afficherEmployes();


        System.out.println("Liste des départements:");
        affectations.afficherDepartements();


        System.out.println("Recherche d'employés:");
        System.out.println("Recherche de e1: " + affectations.rechercherEmploye(e1));
        System.out.println("Recherche de e5 (non ajouté): " + affectations.rechercherEmploye(e5));


        System.out.println("Recherche de départements:");
        System.out.println(" Recherche de d1: " + affectations.rechercherDepartement(d1));
        System.out.println(" Recherche de d4 (non utilisé): " + affectations.rechercherDepartement(d4));





        System.out.println("Suppression de e3 du département Marketing:");
        affectations.supprimerEmployeEtDepartement(e3, d3);
        affectations.afficherEmployesEtDepartements();


        System.out.println("Suppression de e1 avec mauvais département:");
        affectations.supprimerEmployeEtDepartement(e1, d2);
        affectations.afficherEmployesEtDepartements();



        System.out.println("Suppression d'un employé e2:");
        affectations.supprimerEmploye(e2);
        affectations.afficherEmployesEtDepartements();

        affectations.ajouterEmployeDepartement(e5, d4);




        System.out.println("   Affectations avant tri par ID Employé (dans HashMap):");
        affectations.afficherEmployesEtDepartements();

        System.out.println("  Affectations après tri par ID Employé (dans TreeMap):");
        TreeMap<Employe, Departement> mapTriee = affectations.trierMap();
        for (Map.Entry<Employe, Departement> entry : mapTriee.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }




    }
}


