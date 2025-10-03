public class Zoo {

    static final int MAX_CAGES = 25;
    Animal [] animals;
    String name;
    String city;
    int nbrCage;
    int animalCount=0;

    Zoo(String name,String city,int nbrCage){
        if(nbrCage>MAX_CAGES){
            this.nbrCage=MAX_CAGES;}
        else {
            this.nbrCage=nbrCage;
        }

        this.animals=new Animal[this.nbrCage];
        this.name=name;
        this.city=city;


    }
    void displayZoo(){
        System.out.println("Le nom du Zoo : "+name);
        System.out.println("City: "+city);
        System.out.println("NbrCage: "+nbrCage);
    }

    @Override
    public String toString() {
        return "Zoo : nom='" + name + "', ville='" + city + "', cages=" + nbrCage + ".";
    }
    //instruction 10
    boolean addAnimal(Animal animal){
        if(searchAnimal(animal)==-1){
            if(animalCount <nbrCage) {
                animals[animalCount] = animal;
                animalCount++;
                return true;
            }
            else
            {
                System.out.println("ajout échoué ");
                return false;
            }
        }
        else{
            System.out.println("existe déja ");
            return false;
        }}


    //Instruction 11
    void afficheAnimaux(){
        for(int i=0;i<animalCount;i++){

            System.out.println(animals[i]);

        }
    }

    int searchAnimal(Animal animal){
        for(int i=0;i<animalCount;i++){
            if(animals[i].name.equals(animal.name)){
                return i;
            }
        }
        return -1;
    }

    //Instruction13
    boolean removeAnimal(Animal animal){
        if(searchAnimal(animal)!=-1){
            for(int i=searchAnimal(animal);i<animalCount-1;i++){
                animals[i]=animals[i+1];
            }
            animals[animalCount - 1] = null;
            animalCount--;
            System.out.println("Animal supprimé avec succès");
            return true;
        }
        else {
            System.out.println("Cet animal n'existe pas dans le zoo");
            return false;
        }
    }

    //Instruction 15
    boolean isZooFull(){
        if (animalCount==nbrCage) {
            System.out.println("Le zoo est plein");
            return true;
        }
        else {
            System.out.println("Le zoo n'est pas plein");
            return false;
        }
    }


    static Zoo compareZoo(Zoo z1, Zoo z2){
        if (z1.animalCount>z2.animalCount){
            return z1;
        }
        else
        {
            return z2;
        }
    }



}


