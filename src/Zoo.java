public class Zoo {
    Animal [] animals;
    String name;
    String city;
    int nbrCage=25;
    Zoo(String name,String city,int nbrCage){
        this.animals=new Animal[nbrCage];
        this.name=name;
        this.city=city;
        this.nbrCage=nbrCage;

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


}

