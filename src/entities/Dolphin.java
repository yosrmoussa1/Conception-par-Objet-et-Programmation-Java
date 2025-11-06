package entities;


public class Dolphin extends Aquatic {
    private float swimmingSpeed;

    public Dolphin() {
        super();
        swimmingSpeed = 0;
    }

    public Dolphin(String family, String name, int age, boolean isMammal, String habitat, float swimmingSpeed) {
        super(family, name, age, isMammal, habitat);
        this.swimmingSpeed = swimmingSpeed;

    }

    public float getSwimmingSpeed() {
        return swimmingSpeed;
    }
    public void setSwimmingSpeed(float swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public String toString() {
        return "Dauphin : famille = " + super.family + ", nom = " + super.name + ", age = " + super.age + ", mammifere = " + super.isMammal + ", habitat = " + habitat + ", swimmingSpeed = " + swimmingSpeed +".";
    }

    public void swim(){
        System.out.println("This dolphin is swimming.");
    }

}
