public class Attraction {
    private String nom;
    private double cout;
    private ConditionAge conditionAge;
    private int nbPersonnes;
    private double recette;
    public Attraction(String nom, double cout, ConditionAge conditionAge) {
        this.nom=nom;
        this.cout=cout;
        this.conditionAge=conditionAge;
        this.nbPersonnes=0;
        this.recette=0;
    }
     public void affiche() {
        System.out.println("Attraction: "+nom +" Coût: "+cout+" DT Condition d'age: "+conditionAge.getAgeMin() + " ans minimum Nombre de personnes: " + nbPersonnes + " Recette: " + recette + " dinars");
    }
    public void utilise(Personne p) throws AccesInterditException{
        if (!conditionAge.accesPossible(p)) {
            throw new AccesInterditException("Accès interdit: " + p.getNom() + " n'a pas l'âge requis");
        }
        nbPersonnes++;
        recette += cout;
        System.out.println(p.getNom()+" a utilisé l'attraction "+nom);
    }
    public String getNom(){
        return nom;
    }
    public double getCout(){
        return cout;
    }
    public ConditionAge getConditionAge(){
        return conditionAge;
    }
    public int getNbPersonnes(){
        return nbPersonnes;
    }
    public double getRecette(){
        return recette;
    }
}