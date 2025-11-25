public class Movie extends Content{
    private int duration;

    public Movie(String title, String genre, boolean isFree, int duration) {
        super(title, genre, isFree);
        this.duration = duration;
    }
    public void afficheDetails(){
        System.out.println("Titre: "+title+"\n Genre: "+genre+"\nContenant payant: "+isFree+"\nDurée: "+duration);
    }
    public int getDuration(){
        return duration;
    }
}
