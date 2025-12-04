public class Departement implements Comparable <Departement>{
    int id;
    String nomDepartement;
    int nbEmploye;

    public Departement() {}
    public Departement(int id, String nomDepartement, int nbEmploye) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nbEmploye = nbEmploye;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNomDepartement() {
        return nomDepartement;
    }
    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }
    public int getNbEmploye() {
        return nbEmploye;
    }
    public void setNbEmploye(int nbEmploye) {
        this.nbEmploye = nbEmploye;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() == obj.getClass()) {
            Departement other = (Departement) obj;
            return this.id == other.id && this.nomDepartement == other.nomDepartement;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Departement { id: "+ this.id+", NomDepartement: "+this.nomDepartement+", NbEmploye: "+this.nbEmploye +"}";
    }

    @Override
    public int compareTo(Departement o) {
        return this.id-o.id;
    }
}
