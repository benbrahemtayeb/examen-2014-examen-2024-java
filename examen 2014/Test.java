public class Test {
    public static void main(String[] args) {
        ParcAttraction parc=new ParcAttraction("king kong", 12);
        ConditionAge c1=new ConditionAge(6);
        ConditionAge c2=new ConditionAge(13);
        Attraction kraheb=new Attraction("kraheb", 3.0, c1);
        Attraction trampoline=new Attraction("trampoline", 20.0, c2);
        parc.ajouteAttraction(kraheb);
        parc.ajouteAttraction(trampoline);
        Personne p1=new Personne("Mohsen", 7, 6);
        Personne p2=new Personne("Hamadi", 25, 175);
        Personne p3=new Personne("Rayen", 3, 95);
        try{
            kraheb.utilise(p1);
        }catch(AccesInterditException e){
            System.out.println(e.getMessage());
        }
        try{
            trampoline.utilise(p2);
        }catch(AccesInterditException e){
            System.out.println(e.getMessage());
        }   
        try{
            trampoline.utilise(p3);
        }catch(AccesInterditException e){
            System.out.println(e.getMessage());
        }
        parc.affiche();
    }
}