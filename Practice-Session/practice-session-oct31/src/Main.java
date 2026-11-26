import static java.lang.System.out;

class Parent{
    public String ownerName;
    public String registrationNumber;
    public int duration;

    public Parent(){

    }
    public Parent(String ownerName, String registrationNumber,int duration){
        this.ownerName=ownerName;
        this.registrationNumber=registrationNumber;
        this.duration=duration;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public void setRegistrationNumber(String registrationNumber){
        this.registrationNumber=registrationNumber;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getDuration() {
        return duration;
    }

}
class Child extends Parent {
    public String vechile;
    public Child(){
        //super(ownerName, registrationNumber, duration);
    }
    public Child(String ownerName,String registrationNumber,int duration, String vechile ){
       super(ownerName, registrationNumber, duration);
        this.vechile=vechile;
    }

    public void setVechile(String vechile) {
        this.vechile = vechile;
    }

    public String getVechile() {
        return vechile;
    }

    public int calculationParking() {
        int result=0;
        if(vechile.equals("bike")){

            result=20*duration;
            return result;

        }else if(vechile.equals("Electric car")){
            result=30*duration;

            return result;
        }else if(vechile.equals("car")){
            result=50*duration;
        }

        return result;
    }
}
public class Main {
    public static void main(String[] args) {

        Child object =new Child("saicharan","TS07gx1100",2,"car");
        int result=object.calculationParking();
        out.println("Owner Name :"+ object.getOwnerName());
        out.println("Vechile Name  :"+ object.getVechile());
        if(object.getVechile().equals("car") || object.getVechile().equals("E-car")){
            out.println("Vechile is  4 wheeler ");
        }else if(object.getVechile().equals("bike")){
            out.println("Vechile is 2 wheeler ");
        }
        out.println("Registration Number :"+ object.getRegistrationNumber());
        out.println("Parking Duration  :"+ object.getDuration())
        ;
        out.println("Total  to pay for parking :"+ result);

        out.println("Thank you for  using parking");


    }
}