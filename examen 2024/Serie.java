public class Serie extends Content{
    private int nbEpisodes;
    private int dureeEpisode;
    public Serie(String title, String genre, boolean isFree, int nbEpisodes, int dureeEpisode) {
        super(title, genre, isFree);
        this.nbEpisodes = nbEpisodes;
        this.dureeEpisode = dureeEpisode;
    }
    public void afficheDetails(){
        System.out.println("Titre: "+title+"\n Genre: "+genre+"\nContenant payant: "+isFree+"\nNombre d'eps: "+nbEpisodes+"\nDuree d'ep: "+dureeEpisode+"\n");
    }
    public int getDuration(){
        return nbEpisodes*dureeEpisode;
    }
}
