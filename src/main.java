import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        SocieteArrayList S = new SocieteArrayList();
        Employe e1 = new Employe(6, "Dridi", "Ali", "Informatique", 3);
        Employe e2 = new Employe(5,  "Maddouri", "Bechir", "RH", 2);
        Employe e3 = new Employe(3, "Bannani", "Chadli", "Informatique", 4);
        Employe e4 = new Employe(4, "Gabsi", "Sami", "RH", 2);
        Employe e5 = new Employe(1, "Cherif", "Dorra", "Informatique", 3);
        Employe e6 = new Employe(2, "Trabelsi", "Mohamed", "Informatique", 4);
        S.ajouterEmploye(e1);
        S.ajouterEmploye(e2);
        S.ajouterEmploye(e3);
        S.ajouterEmploye(e4);
        S.ajouterEmploye(e5);
        S.ajouterEmploye(e6);
        S.displayEmploye();
        System.out.println(S.rechercherEmploye(e3));
        S.supprimerEmploye(e3);
        System.out.println(S.rechercherEmploye("Dridi"));
        System.out.println(S.rechercherEmploye("Yosr"));
        System.out.println(S.rechercherEmploye(e3));
        System.out.println("Tri naturel (par id):");
        S.trierEmployeParId();
        S.displayEmploye();
        System.out.println("Tri personnalisé (par département, puis grade, puis nom)");
        S.trierEmployeParNomDepartementEtGrade();
        S.displayEmploye();

        System.out.println("Recherche par departement (Informatique)");
       List<Employe> D1=S.rechercherParDepartement("Informatique");
        for(Employe e : D1) {
            System.out.println(e);
        }
        System.out.println("Recherche par departement (RH)");
        List<Employe> D2=S.rechercherParDepartement("RH");
        for(Employe e : D2) {
            System.out.println(e);
        }




    }
}
