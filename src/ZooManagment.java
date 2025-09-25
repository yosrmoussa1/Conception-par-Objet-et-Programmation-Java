

// instruction 5
/*
public class ZooManagment {

    public static void main(String args[]) {
        Animal lion = new Animal();
        Zoo myZoo = new Zoo();

        lion.age=5;
        lion.name="simba";
        lion.family="lions";
        lion.isMammal=true;


        myZoo.name="belvedere";
        myZoo.city="tunis";
        myZoo.nbrCage=25;



    }
}

 */
//istruction6
/*
public class ZooManagment {

    public static void main(String args[]) {
        Animal lion = new Animal("lions", "simba",5,true);
        Zoo myZoo = new Zoo("belvedere","tunis",25);




    }
}
*/
//instruction 7
/*


public class ZooManagment {

    public static void main(String args[]) {
        Animal lion = new Animal("lions", "simba",10,true);
        Animal giraffe = new Animal("girafe", "giraffides",8,true);
        Animal lion2 = new Animal("lions", "felins",10,true);
        Animal crocodile = new Animal("crocodile", "reptiles",10,false);
        Zoo myZoo = new Zoo("belvedere","tunis",25);






    }
}

 */

// instruction 8


/*
public class ZooManagment {

    public static void main(String args[]) {

        Zoo myZoo = new Zoo("belvedere","tunis",25);

        myZoo.displayZoo();
        System.out.println(myZoo.toString());
        System.out.println(myZoo);





    }
}

 */
//instruction 9


public class ZooManagment {

    public static void main(String args[]) {

        Zoo myZoo = new Zoo("belvedere","tunis",25);
        Animal lion = new Animal("lions", "simba",10,true);

        System.out.println(myZoo);
        System.out.println(lion);





    }
}