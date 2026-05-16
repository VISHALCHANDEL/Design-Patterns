public class MusicAdapter implements MusicPlayer{

    private OldSpeaker oldSpeaker;

    public MusicAdapter(OldSpeaker oldSpeaker){
        this.oldSpeaker = oldSpeaker;
    }

    public void play(){
        oldSpeaker.playMusic();
    }
}
