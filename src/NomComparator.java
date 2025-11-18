import java.util.Comparator;

public class NomComparator implements Comparator<Departement> {
    @Override
    public int compare(Departement e1, Departement e2) {
        return e2.getNomDepartement().compareTo(e1.getNomDepartement());
    }
}
