public class main {
    public static void main(String[]args) {
        StreamingPlatform platform=new StreamingPlatform(50, 20);
        Movie inception=new Movie("Inception", "Sci-Fi", false, 148);
        Serie strangerThings=new Serie("Stranger Things", "Thriller", false, 25, 50);
        Movie charlieChaplin=new Movie("Charlie Chaplin", "Comedy", true, 75);
        Serie friends=new Serie("Friends", "Comedy", true, 236, 22);
        platform.addContent(inception);
        platform.addContent(strangerThings);
        platform.addContent(charlieChaplin);
        platform.addContent(friends);
        System.out.println("=== CONTENUS DISPONIBLES ===");
        inception.afficheDetails();
        strangerThings.afficheDetails();
        charlieChaplin.afficheDetails();
        friends.afficheDetails();
        System.out.println();
        User imene=new User("Imene", false);
        User jihene=new User("Jihene", true);
        platform.addUser(imene);
        platform.addUser(jihene);
        System.out.println("SESSIONS DE VISIONNAGE ");
        System.out.println("\n--- Imene (sans abonnement) ---");
        try{
            platform.playContent(imene, "Inception");
        }catch(ContentNotFoundException | AccessDeniedException e){
            System.out.println("Erreur: "+ e.getMessage());
        }
        try{
            platform.playContent(imene, "Charlie Chaplin");
        }catch(ContentNotFoundException | AccessDeniedException e){
            System.out.println("Erreur: "+e.getMessage());
        }
        System.out.println("\nJihene (avec abonnement) ");
        try{
            platform.playContent(jihene, "Stranger Things");
        }catch(ContentNotFoundException | AccessDeniedException e){
            System.out.println("Erreur: "+e.getMessage());
        }
        try{
            platform.playContent(jihene, "Friends");
        }catch(ContentNotFoundException | AccessDeniedException e){
            System.out.println("Erreur: "+e.getMessage());
        }
        System.out.println("\n contenu inexistant ");
        try{
            platform.playContent(jihene, "Titanic");
        }catch(ContentNotFoundException | AccessDeniedException e){
            System.out.println("Erreur: "+e.getMessage());
        }
        System.out.println("\nrecommandation pour jihen ");
        Content[] recommendations = platform.getRecommendations(jihene);
        if (recommendations.length==0) {
            System.out.println("Aucune recommandation dispo");
        } else {
            System.out.println("Recommandations (" + recommendations.length + "):");
            for (Content rec : recommendations) {
                rec.afficheDetails();
            }
        }
    }
}