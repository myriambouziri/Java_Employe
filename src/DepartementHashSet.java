import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {

    Set<Departement> myHashSet = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement o) {
        myHashSet.add(o);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : myHashSet) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {
        return myHashSet.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        myHashSet.remove(departement);
    }

    @Override
    public void afficherDepartement() {
        if (myHashSet.isEmpty()) {
            System.out.println("Aucun département.");
        } else {
            for (Departement d : myHashSet) {
                System.out.println(d);
            }
        }
    }

    @Override
    public void trierDepartementsParId() {
        TreeSet<Departement> treeById = new TreeSet<>();

        treeById.addAll(myHashSet);


    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        TreeSet<Departement> treeByNomAndNbEmp = new TreeSet<>(new NomComparator().thenComparing(new NbreEmployeComparator()));

        treeByNomAndNbEmp.addAll(myHashSet);


    }
}
