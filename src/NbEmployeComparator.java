import java.util.Comparator;

public class NbEmployeComparator implements Comparator<Departement> {
    @Override
    public int compare(Departement e1, Departement e2) {
        return e1.getNbEmploye() -e2.getNbEmploye();
    }
}
