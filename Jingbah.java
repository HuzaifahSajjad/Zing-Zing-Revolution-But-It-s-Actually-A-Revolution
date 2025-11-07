public class Jingbah extends SupremeBoohbah{
    Jingbah() {
        super();
        this.name = "Jingbah";
        System.out.println("Jingbah seeks harmony between Supreme and Rebels.");
    }
    @Override
    public void command(){
        System.out.println(this.name + " says: Let's all take a deep breath.");
    }
    public void command(String message, boolean whisper){
        if (whisper){
            System.out.println(this.name + " softly says: " + message);
        } else {
            System.out.println(this.name + " says: " + message);
        }
    }
}