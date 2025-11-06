package entities;

public abstract class Aquatic extends Animal {
    protected String habitat;

    public Aquatic() {
        super();
        habitat="";

    }
    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }


    @Override
    public String toString() {
        return "Aquatic : famille = " + super.family + ", nom = " + super.name + ", age = " + super.age + ", mammifere = " + super.isMammal + ", habitat = " + habitat +".";
    }

    public abstract  void swim();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass() ) return false;
        Aquatic aqu = (Aquatic) o;
        return habitat.equals(aqu.habitat) && (name.equals(aqu.name)) && (age==aqu.age);


    }

    }

