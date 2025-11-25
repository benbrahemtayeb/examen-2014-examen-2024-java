public class StreamingPlatform {
    private Content[] contenus;
    private User[] utilisateurs;
    private int nbContenus;
    private int nbUtilisateurs;
    public StreamingPlatform(int capaciteContenus, int capaciteUtilisateurs) {
        contenus=new Content[capaciteContenus];
        utilisateurs=new User[capaciteUtilisateurs];
        nbContenus=0;
        nbUtilisateurs=0;
    }
    public void addContent(Content content){
        if (nbContenus<100) {
            contenus[nbContenus] = content;
            nbContenus++;
        } else {
            System.out.println("Capacité est maximale");
        }
    }
    public void addUser(User user){
        if (nbUtilisateurs<100) {
            utilisateurs[nbUtilisateurs]=user;
            nbUtilisateurs++;
        } else {
            System.out.println("Capacité est maximale");
        }
    }
    public Content findContent(String t) throws ContentNotFoundException{
        for(int i=0;i<nbContenus;i++){
            if(contenus[i].title.equals(t)){
                return contenus[i];
            }
        }
        throw new ContentNotFoundException("n'existe pas");
    }
    public void playContent(User user, String title) throws ContentNotFoundException, AccessDeniedException{
        Content content=findContent(title);
        if(content!=null){
            if(user.canPlay(content)){
                content.play();
                user.addWatchedContent(content);
            }else{
                throw new AccessDeniedException("L'utilisateur n'a pas la permission.");
            }
        }
    }
    public Content[] getRecommendations(User user) {
        Content[] recs=new Content[10];
        int count=0;
        String[] genres=user.getWatchedGenres();
        for (int i=0; i < nbContenus && count < 10; i++) {
            Content c=contenus[i];
            boolean watched = false;
            for (int j=0;j<user.getNbWatched();j++) {
                if (user.getWatchedContent()[j] == c) {
                    watched = true;
                    break;
                }
            }
            if (!watched) {
                for (String g : genres) {
                    if (c.genre.equals(g)) {
                        recs[count++]=c;
                        break;
                    }
                }
            }
        }
        Content[] result=new Content[count];
        for (int i=0;i<count;i++) {
            result[i]=recs[i];
        }
        return result;
    }
}
