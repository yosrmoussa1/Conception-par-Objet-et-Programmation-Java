package main;
import entities.*;

public class ZooManagment {


        public static void main(String args[]) {


            Zoo zoo1 = new Zoo("Zoo National", "Tunis", 20);

            Zoo myZoo = new Zoo("belvedere","tunis",3);
            Animal lion = new Animal("lions", "simba",10,true);
            Animal lion1 = new Animal("lions", "simba1",-10,true);
            Animal girafe = new Animal("girafe", "giraffides",8,true);
            Animal lion2 = new Animal("lions", "felins",10,true);
            Animal crocodile = new Animal("crocodile", "reptiles",10,false);
            System.out.println(myZoo);

            try {
                myZoo.addAnimal(lion);
            }catch(ZooFullException e){
                System.out.println(e.getMessage());
            }catch (InvalidAgeException ex) {
               System.out.println(ex.getMessage());
            }finally {
                System.out.println("Nombre d'animaux : "+ myZoo.getAnimalCount());
            }

            try {
                myZoo.addAnimal(girafe);
            }catch(ZooFullException e){
                System.out.println(e.getMessage());
            }catch (InvalidAgeException ex) {
                System.out.println(ex.getMessage());
            }
            finally {
                System.out.println( "Nombre d'animaux : "+myZoo.getAnimalCount());
            }

            try {
                myZoo.addAnimal(lion1);
            }catch(ZooFullException e){
                System.out.println(e.getMessage());
            }catch(InvalidAgeException ex){
                System.out.println(ex.getMessage());
            }
            finally {
                System.out.println("Nombre d'animaux : "+ myZoo.getAnimalCount());
            }

            try {
                myZoo.addAnimal(lion2);
            }catch(ZooFullException e){
                System.out.println(e.getMessage());
            }catch(InvalidAgeException ex){
                System.out.println(ex.getMessage());
            }
            finally {
                System.out.println( "Nombre d'animaux : "+ myZoo.getAnimalCount());
            }
            try {
                myZoo.addAnimal(crocodile);
            }catch(ZooFullException e){
                System.out.println(e.getMessage());
            }catch (InvalidAgeException ex) {
                System.out.println(ex.getMessage());
            }
            finally {
                System.out.println("Nombre d'animaux : "+ myZoo.getAnimalCount());
            }
            myZoo.afficheAnimaux();



























            /*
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


*/







        }
    }

