import java.util.Comparator;

public class NbreEmployeComparator implements Comparator<Departement> {
    @Override
    public int compare(Departement e1, Departement e2) {
        return e2.getNombreEmplyes()-e1.getNombreEmplyes();
    }
}
