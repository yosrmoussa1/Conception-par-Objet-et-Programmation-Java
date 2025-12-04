import java.util.Map;
import java.util.TreeMap;

public class main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        ;
        Departement d1 = new Departement(3, "Marketing", 18);
        Departement d2 = new Departement(1, "Informatique", 25);
        Departement d3 = new Departement(5, "Finance", 20);
        Departement d4 = new Departement(2, "Ressources Humaines", 15);
        Departement d5 = new Departement(4, "Informatique", 30);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);
        gestion.ajouterDepartement(d4);
        gestion.ajouterDepartement(d5);
        gestion.ajouterDepartement(d1);
        gestion.afficherDepartements();


        System.out.println("Recherche par nom du département :");
       System.out.println(gestion.rechercherDepartement("Finance"));
        System.out.println(gestion.rechercherDepartement("Production"));

        System.out.println("Recherche par département :");
        Departement d6 = new Departement(2, "Ressources Humaines", 15);
        System.out.println(gestion.rechercherDepartement(d6));
        System.out.println(gestion.rechercherDepartement(d4));

        System.out.println("Tri par id du département :");
        gestion. trierDepartementParId();

        System.out.println("Tri par nom du département et nombre d'employés:");
        gestion.trierDepartementsParNomEtNombreEmployes();


        gestion.supprimerDepartement(d3);
        System.out.println("Après suppression :");
        gestion.afficherDepartements();



    }
}

