package Adpaters;
import Cloud.*;
public class OneDriveAdapter {
     private OneDrive o;

    public OneDriveAdapter(OneDrive o){
        this.o = o;
    }

    @Override
    public void upload(String fileName){
        o.uploadToOneDrive(fileName);
    } 
}
