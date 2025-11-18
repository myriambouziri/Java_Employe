public class Departement implements Comparable<Departement> {
    private int id;
    private String nomDepartement;
    private int nombreEmplyes;
    public Departement(){}
    public Departement(int id, String nomDeparement, int nombreEmplyes) {
        this.id = id;
        this.nomDepartement = nomDeparement;
        this.nombreEmplyes = nombreEmplyes;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNomDepartement() {
        return nomDepartement;
    }
    public void setNomDeparement(String nomDeparement) {
        this.nomDepartement = nomDeparement;
    }
    public int getNombreEmplyes() {
        return nombreEmplyes;
    }
    public void setNombreEmplyes(int nombreEmplyes) {
        this.nombreEmplyes = nombreEmplyes;
    }

    public boolean equals(Object o){
        if (o==null)return false;
        if (o==this)return true;
        if (o instanceof Departement dep){
            return id == dep.id && nomDepartement.equals(dep.nomDepartement);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nomDeparement='" + nomDepartement + '\'' +
                ", nombreEmplyes=" + nombreEmplyes +
                '}';
    }

    @Override
    public int compareTo(Departement o) {
        return this.id-o.id;
    }
}
