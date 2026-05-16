
public class Main {

    public static void main(String[] args) {
        CloudService c = null;

        System.out.println("Choose Cloud:");
        System.out.println("Enter Number:");

        System.out.println("1.Google Cloud");
        System.out.println("2.OneDrive");
        System.out.println("3.DropBox");


        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        System.out.println("Enter file Name:");
        String name = sc.nextLine();

        
        switch(num){
            case 1 ->{
                c = new GoogleAdapter(new Google());
                c.upload(name);
            }
            case 2 ->{
                c = new OneDriveAdapter(new OneDrive());
                c.upload(name);
            }
            case 3 ->{
                c = new DropBoxAdapter(new DropBox());
                c.upload(name);
            }
            default ->{
                System.out.println("Choose Valid Cloud Service");
            }
        }
    }
}