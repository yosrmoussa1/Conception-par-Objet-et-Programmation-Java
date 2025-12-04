import java.util.Comparator;

public class NomDepartEComparator implements Comparator<Employe> {
    @Override
    public int compare(Employe o1, Employe o2) {
        return o1.getNomDepart().compareTo(o2.getNomDepart());
    }
}
