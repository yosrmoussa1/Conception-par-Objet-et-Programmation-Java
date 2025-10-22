package entities;

public class Terrestrial extends Animal {
    private int nbrLegs;

        public Terrestrial() {}


    public Terrestrial(String family, String name, int age, boolean isMammal,int nbrLegs) {
            super(family, name, age, isMammal);
            this.nbrLegs = nbrLegs;
    }


    public float getNbrLegs() {
            return nbrLegs;
    }
    public void setNbrLegs(int nbrLegs) {
            this.nbrLegs=nbrLegs;
    }

    @Override
    public String toString() {
            return "Terrestrial : famille= " + super.family + ", nom= " + super.name + ", age = " + super.age + ", mammifere = " + super.isMammal + ", nbrLegs = " +  nbrLegs + ".";
    }
}
