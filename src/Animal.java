public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;


    Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    @Override
    public String toString() {
        return "Animal : famille='" + family + "', nom='" + name + "', age=" + age + ", mammifere=" + isMammal + ".";
    }

}