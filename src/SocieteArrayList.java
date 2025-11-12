import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
public class SocieteArrayList implements IGestion<Employe>,IRechercherAvancee<Employe>{
    private ArrayList<Employe> employees=new ArrayList<>();
    @Override
    public void ajouterEmploye(Employe employe){
        employees.add(employe);
    }
    @Override
    public boolean rechercherEmploye(String nom){
        for(Employe e:employees){
            if(e.getNom().equals(nom)){
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean rechercherEmploye(Employe employe){
        for(Employe e:employees){
            if(e.getNom().equals(employe.getNom())){
                return true;
            }
        }
        return false;
    }
    @Override
    public void supprimerEmploye(Employe employe){
        employees.remove(employe);
    }
    @Override
    public void displayEmploye(){
        for(Employe e:employees){
            System.out.println(e.toString());
        }
    }
    @Override
    public void trierEmployeParId(){
        Collections.sort(employees);
    }
    public void trierEmployeParNomDepatementEtGrade(){
        Collections.sort(employees, new DepartementComparator().thenComparing(new GradeComparator()));
    }

    @Override
    public List<Employe> rechercherParDepartement (String nomDepartement){
        List<Employe> employees=new ArrayList<>();
        for (Employe e:employees){
            if(e.getNomDeparement().equalsIgnoreCase(nomDepartement)){
                employees.add(e);
            }
        }
        return employees;
    }

}
