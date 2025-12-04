import java.util.Comparator;

public class NomDepartementComparator implements Comparator<Departement> {
    @Override
    public int compare(Departement e1, Departement e2) {
        return e1.getNomDepartement().compareTo(e2.getNomDepartement());
    }

}
