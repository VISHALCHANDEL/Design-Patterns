package Source.Adapters;

import Source.CloudService;
import Source.Cloud.DropBox;

public class DropBoxAdapter implements CloudService{
     private DropBox d;

   public DropBoxAdapter(DropBox var1) {
      this.d = var1;
   }

   public void upload(String var1) {
      this.d.uploadToDropBox(var1);
   }
}
