import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement <Departement>{

    private Set<Departement> departements;
    public DepartementHashSet() {
        this.departements = new HashSet<>();
    }
    @Override
    public void ajouterDepartement(Departement departement) {
        departements.add(departement);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for(Departement dpt :departements){
            if (dpt.getNomDepartement().equals(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {

        return departements.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        departements.remove(departement);

    }

    @Override
    public void afficherDepartements() {
        System.out.println(departements);

    }

    @Override
    public void trierDepartementParId() {
        TreeSet<Departement> DepTrie = new TreeSet<>(departements);
        System.out.println(DepTrie);

    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        TreeSet <Departement> depTrie1 = new TreeSet<>(new NomDepartementComparator().thenComparing(new NbEmployeComparator()));
        depTrie1.addAll(departements);
        System.out.println(depTrie1);
    }
}
