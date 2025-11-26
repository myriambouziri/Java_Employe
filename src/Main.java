



import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        //SocieteArrayList list = new SocieteArrayList();
        Employe e = new Employe(1, "Myriam", "Bouziri", "Finance", 95);
        //list.ajouterEmploye(e);
        Employe e1 = new Employe(30, "Khouloud", "Bhy", "IT", 90);
        //list.ajouterEmploye(e);
        Employe e2 = new Employe(76, "Zaineb", "Louati", "Marketing", 85);
        //list.ajouterEmploye(e);

        //List<Employe> finance = list.rechercherParDepartement("finance");
        //for (Employe employe : finance) {
        //    System.out.println(e);
        // }
        /// /////
        //DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(3, "IT", 25);
        Departement d2 = new Departement(1, "Finance", 15);
        Departement d3 = new Departement(2, "RH", 10);
        Departement d4 = new Departement(4, "IT", 30);  // même nom, nb diff

        //dhs.ajouterDepartement(d1);
        //dhs.ajouterDepartement(d2);
        //dhs.ajouterDepartement(d3);
        //dhs.ajouterDepartement(d4);


        //dhs.afficherDepartement();


        //dhs.rechercherDepartement("Finance");
        //dhs.rechercherDepartement("Marketing");


        //dhs.trierDepartementsParId();


        //dhs.trierDepartementsParNomEtNombreEmployes();


        //dhs.supprimerDepartement(d2);
        //dhs.afficherDepartement();

        /// /////

        AffectationHashMap affect = new AffectationHashMap();
        affect.ajouterEmployeDepartement(e1,d1);
        affect.ajouterEmployeDepartement(e2,d2);
        affect.ajouterEmployeDepartement(e,d1);

        affect.afficherEmployesEtDepartement();

        affect.ajouterEmployeDepartement(e1,d2);

        affect.supprimerEmploye(e);

        affect.supprimerEmployesEtDepartement(e,d1);

        affect.afficherEmployes();
        affect.afficherDepartements();

        System.out.println("Map triee");
        System.out.println(affect.trierMap());
    }
}