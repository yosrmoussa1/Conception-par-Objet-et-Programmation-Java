import java.util.Scanner;
public class ZooManagment {
    //instruction1
    /*
    public static void main( String[] args){
        int nbrCages=20;
        String zooName="my zoo";
        System.out.println(zooName + " comporte "+ nbrCages+" cages");
    }}

     */
//instruction 2 et 3


    public static void main( String[] args){
        int nbrCages=-1;
        String zooName="";
        Scanner sc = new Scanner(System.in);
        while(zooName.trim().isEmpty())
        {System.out.println("Donnez le nom de zoo : ");
            zooName = sc.nextLine();}

        while(nbrCages<=0)
        {System.out.println("Donnez le nombre de cages (positif) : ");
            nbrCages = sc.nextInt();
            if (nbrCages<=0){
                System.out.println("Le nombre de cages doit etre positif ! ");
            }}

        System.out.println(zooName + " comporte "+ nbrCages+" cages");
        sc.close();

    }
}