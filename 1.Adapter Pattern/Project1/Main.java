public class Main {

    public static void main(String[] args){

        OldSpeaker oldSpeaker = new OldSpeaker();

        MusicPlayer player = new MusicAdapter(oldSpeaker);

        player.play();
        
    }
    
}
