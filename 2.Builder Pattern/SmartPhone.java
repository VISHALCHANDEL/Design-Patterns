class Phone{
    String name;
    String processor;
    Double ram;
    Double storage;
    Integer cameraMp;
    Boolean has5g;
    Boolean hasFingerprint;
   
    public Phone(){

    }
    public Phone(Builder b){
        this. name = b.name;
        this.processor  =b.processor;
        this.ram = b.ram;
        this.storage = b.storage;
        this.cameraMp = b.cameraMp;
        this.has5g = b.has5g;
        this.hasFingerprint = b.hasFingerprint;
    }



    public void show(){
        System.out.println(this.name);
        System.out.println(this.processor);
        System.out.println(this.ram);
        System.out.println(this.storage);
        System.out.println(this.cameraMp);
        System.out.println(this.has5g);
        System.out.println(this.hasFingerprint);
    }



    class Builder{
        String name;
        String processor;
        Double ram;
        Double storage;
        Integer cameraMp;
        Boolean has5g;
        Boolean hasFingerprint;

        public Builder(String name, String processor){
            this.name = name;
            this.processor = processor;
        }

        Builder setRam(Double ram){
            this.ram = ram;
            return this;
        }
        Builder setStorage(Double s){
            this.storage = s;
            return this;
        }
        Builder setCamera(Integer i){
            this.cameraMp = i;
            return this;
        }
        Builder setFingerprint(Boolean f){
            this.hasFingerprint = f;
            return this;
        }
        Builder set5g(Boolean g){
            this.has5g = g;
            return this;
        }

        Phone build(){
            return new Phone(this);
        }
    }
    

}

public class SmartPhone {
   public static void main(String[] args) {
    Phone p = new Phone();

    Phone.Builder b= p.new Builder("Xiaomi","snapdragon")
                       .set5g(false).setFingerprint(false)
                       .setCamera(50);
    p = b.build();
   }
}
