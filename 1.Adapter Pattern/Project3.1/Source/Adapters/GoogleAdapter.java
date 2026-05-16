package Source.Adapters;

import Source.CloudService;
import Source.Cloud.Google;

public class GoogleAdapter implements CloudService{
      private Google g;

   public GoogleAdapter(Google g){
    this.g = g;
   }

   @Override
   public void upload(String filename){
    g.uploadToGoogleDrive(filename);
   }
}
