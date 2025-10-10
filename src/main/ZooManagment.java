package main;
import entities.Animal;
import entities.Zoo;
public class ZooManagment {


        public static void main(String args[]) {

            Zoo myZoo = new Zoo("myzoo","tunis",6);
            Animal lion = new Animal("lions", "simba",8,true);
            Animal lion1 = new Animal("lions", "simba1",10,true);
            Animal girafe = new Animal("girafe", "giraffides",8,true);
            Animal lion2 = new Animal("lions", "felins",10,true);
            Animal crocodile = new Animal("crocodile", "reptiles",10,false);
            System.out.println(myZoo);
            System.out.println(lion);
            myZoo.addAnimal(lion);
            myZoo.addAnimal(girafe);
            myZoo.addAnimal(lion1);
            myZoo.addAnimal(lion2);
            myZoo.addAnimal(crocodile);
            myZoo.afficheAnimaux();


            Animal giraffe1 = new Animal("girafe", "giraffides12",8,true);

            System.out.println(myZoo.searchAnimal(giraffe1));
            System.out.println(myZoo.searchAnimal(lion1));
            System.out.println(myZoo.searchAnimal(lion));
            myZoo.isZooFull();

            myZoo.removeAnimal(girafe);
            System.out.println("Tableau d'animaux après la suppression : ");
            myZoo.afficheAnimaux();
            myZoo.isZooFull();

            Zoo zooCentral = new Zoo("Zoo Central", "Tunis", 15);
            zooCentral.addAnimal(lion);
            zooCentral.addAnimal(girafe);

            Zoo zooDesert = new Zoo("Zoo Désert", "Tozeur", 6);
            zooDesert.addAnimal(lion);
            zooDesert.addAnimal(girafe);

            System.out.println(Zoo.compareZoo(myZoo,zooCentral));
            System.out.println(Zoo.compareZoo(zooCentral,zooDesert));









        }
    }

