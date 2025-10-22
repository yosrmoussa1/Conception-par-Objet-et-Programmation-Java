package main;
import entities.Animal;
import entities.Aquatic;
import entities.Dolphin;
import entities.Terrestrial;
import entities.Penguin;
public class ZooManagment {


        public static void main(String args[]) {



            Animal lion = new Animal("lions", "simba",8,true);

            Aquatic aquatic = new Aquatic();
            Dolphin dauphin = new Dolphin();
            Terrestrial terrestrial = new Terrestrial();
            Penguin pingouin =new Penguin();

            Terrestrial elephant = new Terrestrial("Éléphantidés", "Dumbo", 10, true, 4);
            Terrestrial snake = new Terrestrial("Vipéridés", "Kaa", 3, false, 0);
            Aquatic genericFish = new Aquatic("Poisson", "Nemo", 2, false, "Océan");
            Aquatic whale = new Aquatic("Cétacés", "Moby Dick", 15, true, "Mer profonde");
            Penguin penguin1 = new Penguin("Sphéniscidés", "Tux", 4, true, "Antarctique", 50);
            Penguin penguin2 = new Penguin("Sphéniscidés", "Skipper", 6, true, "Pôle Sud", 30);
            Dolphin dauphin1 = new Dolphin("Delphinidés", "Flipper", 8, true, "Océan Atlantique", 35);
            Dolphin dauphin2 = new Dolphin("Delphinidés", "Winter", 12, true, "Golfe du Mexique", 40);

            System.out.println(elephant);
            System.out.println(snake);
            System.out.println(genericFish);
            System.out.println(whale);
            System.out.println(penguin1);
            System.out.println(penguin2);
            System.out.println(dauphin1);
            System.out.println(dauphin2);

            genericFish.swim();
            penguin1.swim();
            dauphin1.swim();














        }
    }

