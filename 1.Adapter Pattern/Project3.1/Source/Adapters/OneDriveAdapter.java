package Source.Adapters;

import Source.CloudService;
import Source.Cloud.OneDrive;

public class OneDriveAdapter implements CloudService{
        private OneDrive o;

    public OneDriveAdapter(OneDrive o){
        this.o = o;
    }

    @Override
    public void upload(String fileName){
        o.uploadToOneDrive(fileName);
    }
}
