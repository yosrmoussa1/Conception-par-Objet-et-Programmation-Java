package entities;

public class Zoo {
    private static final int MAX_CAGES = 25;
    private static final int MAX_AQUATICS = 10;
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCage;
    private int animalCount = 0;
    private int nbAquaticAnimal = 0;
    private Aquatic[] aquaticAnimals;


    public Zoo(String name, String city, int nbrCage) {
        SetNbrCage(nbrCage);
        this.animals = new Animal[this.nbrCage];
        this.aquaticAnimals = new Aquatic[MAX_AQUATICS];
        SetName(name);
        this.city = city;
    }

    public void SetName(String name) {
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du zoo ne peut pas être vide");
        }
        this.name = name;
    }

    public void SetCity(String city) {
        this.city = city;
    }

    public void SetNbrCage(int nbrCage) {
        if (nbrCage < 0 || nbrCage > MAX_CAGES) {
            this.nbrCage = MAX_CAGES;
        } else {
            this.nbrCage = nbrCage;
        }
    }

    public String GetName() {
        return name;
    }

    public String GetCity() {
        return city;
    }

    public int GetNbrCage() {
        return nbrCage;
    }


    public void displayZoo() {
        System.out.println("Le nom du Zoo : " + name);
        System.out.println("City: " + city);
        System.out.println("NbrCage: " + nbrCage);
    }

    public int getAnimalCount() {
            return animalCount;
    }
    public void setAnimalCount(int animalCount) {
        this.animalCount = animalCount;
    }

    @Override
    public String toString() {
        return "Zoo : nom='" + name + "', ville='" + city + "', cages=" + nbrCage + ".";
    }

    public void addAnimal(Animal animal) throws ZooFullException, InvalidAgeException {

        if (animalCount >= animals.length) {
            throw new ZooFullException();
        }
        if(animal.getAge()<0){
            throw new InvalidAgeException();
        }

        animals[animalCount] = animal;
        animalCount++;

    }



    public void afficheAnimaux() {
        for (int i = 0; i < animalCount; i++) {

            System.out.println(animals[i]);

        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }


    public boolean removeAnimal(Animal animal) {
        if (searchAnimal(animal) != -1) {
            for (int i = searchAnimal(animal); i < animalCount - 1; i++) {
                animals[i] = animals[i + 1];
            }
            animals[animalCount - 1] = null;
            animalCount--;
            System.out.println("Animal supprimé avec succès");
            return true;
        } else {
            System.out.println("Cet animal n'existe pas dans le zoo");
            return false;
        }
    }


    public boolean isZooFull() {
        if (animalCount == nbrCage) {
            System.out.println("Le zoo est plein");
            return true;
        } else {
            System.out.println("Le zoo n'est pas plein");
            return false;
        }
    }


    public static Zoo compareZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount > z2.animalCount) {
            return z1;
        } else {
            return z2;
        }
    }


    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbAquaticAnimal < MAX_AQUATICS) {
            aquaticAnimals[nbAquaticAnimal] = aquatic;
            nbAquaticAnimal++;
        } else {
            System.out.println("La zoo est pas plein");
        }

    }

    public void SwimmingAquaticAnimals() {
        for (int i = 0; i < nbAquaticAnimal; i++) {
            this.aquaticAnimals[i].swim();
        }
    }

    public float maxPenguinSwimmingDepth() {
        float maxPenguinSwimmingDepth = 0;
        for (int i = 0; i < nbAquaticAnimal; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                if (maxPenguinSwimmingDepth < ((Penguin) aquaticAnimals[i]).getSwimmingDepth()) {
                    maxPenguinSwimmingDepth = ((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                }
            }
        }

        return maxPenguinSwimmingDepth;

    }

    public void displayNumberOfAquaticByType() {
        int nbPenguin=0;
        int nbDolphin=0;
        for (int i = 0; i < nbAquaticAnimal; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                nbPenguin++;
            }
            else if (aquaticAnimals[i] instanceof Dolphin) {
                nbDolphin++;
            }
        }
        System.out.println("Il existe "+nbDolphin+" dauphins et "+nbPenguin+" penguins");
    }


}
