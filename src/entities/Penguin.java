package entities;

public class Penguin extends Aquatic{
    private float swimmingDepth;

    public Penguin() {
        super();
        this.swimmingDepth=0;
    }
    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) {
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    public float getSwimmingDepth() {
        return swimmingDepth;
    }
    public void setSwimmingDepth(float swimmingDepth) {
        this.swimmingDepth = swimmingDepth;
    }
    @Override
    public String toString() {
        return "Pingouin : famille = " + super.family + ", nom = " + super.name + ", age = " + super.age + ", mammifere = " + super.isMammal + ", habitat = " + habitat + ", swimmingDepth = " + swimmingDepth +".";
    }

    public void swim(){
        System.out.println("This penguin is swimming.");
    }
}
