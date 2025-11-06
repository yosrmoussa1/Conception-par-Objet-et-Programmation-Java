package main;
import entities.*;

public class ZooManagment {


        public static void main(String args[]) {


            Zoo zoo1 = new Zoo("Zoo National", "Tunis", 20);

            Dolphin dauphin = new Dolphin();
            Terrestrial terrestrial = new Terrestrial();
            Penguin pingouin =new Penguin();

            Penguin penguin1 = new Penguin("Sphéniscidés", "Tux", 4, true, "Antarctique", 50);
            Penguin penguin2 = new Penguin("Sphéniscidés", "Skipper", 6, true, "Pôle Sud", 30);
            Dolphin dauphin1 = new Dolphin("Delphinidés", "Flipper", 8, true, "Océan Atlantique", 35);
            Dolphin dauphin2 = new Dolphin("Delphinidés", "Winter", 12, true, "Golfe du Mexique", 40);
            Dolphin dauphin3 = new Dolphin("Delphinidés", "Snowball", 6, false, "Océan Pacifique", 45);
            Dolphin dauphin4 = new Dolphin("Delphinidés", "Snowball", 6, false, "Océan Pacifique", 65);

            //instruction 25
            zoo1.addAquaticAnimal(dauphin1);
            zoo1.addAquaticAnimal(dauphin2);
            zoo1.addAquaticAnimal(penguin2);
            zoo1.addAquaticAnimal(penguin1);
            zoo1.addAquaticAnimal(dauphin3);

            //instruction 26
            zoo1.SwimmingAquaticAnimals();
            //instruction 27
            System.out.println(zoo1.maxPenguinSwimmingDepth());
            //instruction 28
            zoo1.displayNumberOfAquaticByType();
            //instruction 31
            System.out.println(dauphin1.equals(dauphin3));
            System.out.println(dauphin3.equals(dauphin4));










        }
    }

