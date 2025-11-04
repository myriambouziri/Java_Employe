



import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList list = new SocieteArrayList();
        Employe e = new Employe(45, "Myriam", "Bouziri", "Finance", 95);
        list.ajouterEmploye(e);
        Employe e1 = new Employe(30, "Khouloud", "Bhy", "IT", 90);
        list.ajouterEmploye(e);
        Employe e2 = new Employe(76, "Zaineb", "Louati", "Marketing", 85);
        list.ajouterEmploye(e);

        List<Employe> finance = list.rechercherParDepartement("finance");
        for (Employe employe : finance) {
            System.out.println(e);
        }
    }
}