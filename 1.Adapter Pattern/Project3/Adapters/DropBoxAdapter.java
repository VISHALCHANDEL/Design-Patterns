package Adapters;


public class DropBoxAdapter implements CloudService {
    
    private DropBox d;
    public DropBoxAdapter( DropBox d){
        this.d = d;
    }

    @Override
    public void upload(String fileName){
        d.uploadToDropBox(fileName);
    }
}
