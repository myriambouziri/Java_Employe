import java.util.*;

public class AffectationHashMap  {
    Map<Employe,Departement> map = new HashMap<Employe,Departement>();
    public void ajouterEmployeDepartement(Employe e,Departement d){
        if (map.containsKey(e)){
            System.out.println(e.getNom()+" existe deja");
        }else{
            map.put(e,d);
        }
    }
    public void afficherEmployesEtDepartement(){
        for (Map.Entry<Employe,Departement> entry : map.entrySet()){
            System.out.println(entry.getKey()+":"+entry.getValue());
        }
    }
    public void supprimerEmploye(Employe e){
        map.remove(e);
    }
    public void supprimerEmployesEtDepartement(Employe e,Departement d){
        if(map.containsKey(e) && map.get(e).equals(d)){
            map.remove(e);
        }else{
            System.out.println("il n'existe pas cette affectation");
        }
    }
    public void afficherEmployes(){
        Set<Employe> employees = new HashSet<>(map.keySet());
        for (Employe e : employees){
            System.out.println(e);
        }
    }
    public void afficherDepartements(){
        for (Departement d : map.values()){
            System.out.println(d);
        }
    }
    public boolean rechercherEmploye(Employe e){
        return map.containsKey(e);
    }
    public boolean rechercherDepartement(Departement d){
        return map.containsValue(d);
    }
    public TreeMap<Employe,Departement> trierMap(){
        return new TreeMap<>(map);
    }
}
