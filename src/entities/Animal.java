package entities;

public class Animal {
    protected String family;
    protected String name;
    protected int age;
    protected  boolean isMammal;


    public Animal(){
        family="";
        name="";
        age=0;
        isMammal=false;

    }


    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    public String getFamily() {
        return family;
    }
    public void setFamily(String family) {
        this.family = family;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom d'un animal ne peut pas être vide");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age<0) {
            throw new IllegalArgumentException("L'age de l'animal ne peut pas être negative");
        }
        this.age = age;

    }
    @Override
    public String toString() {
        return "Animal : famille = " + family + ", nom = " + name + ", age = " + age + ", mammifere = " + isMammal + ".";
    }

}
