public class User {
    private String name;
    private boolean isSubscribed;
    private Content[] watchedContent;
    private int nbWatched;
    private final int MAX_WATCHED=100;
    public User(String name, boolean isSubscribed) {
        this.name = name;
        this.isSubscribed = isSubscribed;
        nbWatched=0;
        watchedContent=new Content[MAX_WATCHED];
    }
    public boolean canPlay(Content content){
        if(content.isFree || this.isSubscribed)
            return true;
        else
            return false;
    }
    public void addWatchedContent(Content content){
        if(nbWatched<MAX_WATCHED){
            watchedContent[nbWatched]=content;
            nbWatched++;
        }
        else
            System.out.println("\nTableaux est plein!!!!!!!!");
    }
    public String[] getWatchedGenres(){
        String[] tab=new String[nbWatched];
        for(int i=0;i<nbWatched;i++){
            boolean aux=false;
            for(int j=0; j<tab.length;j++){
                if(watchedContent[i].genre.equals(tab[i])){
                    aux=true;
                    break;
                }}
            if (!aux){
            tab[i]=watchedContent[i].genre;}
            }
        return tab;
    }
    public String getName() {
        return name;
    }
    public boolean isSubscribed() {
        return isSubscribed;
    }
    public Content[] getWatchedContent() {
        return watchedContent;
    }
    public int getNbWatched() {
        return nbWatched;
    }
    public int getMAX_WATCHED() {
        return MAX_WATCHED;
    }
    
}


