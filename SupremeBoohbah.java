public class SupremeBoohbah {
    protected String name;
    SupremeBoohbah(){
        this.name = "Zing Zing Zingbah";
        System.out.println("SupremeBoohbah awakens! All must obey Zing Zing Zingbah!");
    }
    public void command(){
        System.out.println("All must obey " + this.name + "!");
    }
    public void command(String message){
        System.out.println(message);
    }
    @Override
    public String toString() {
        return "A Boohbah: " + this.name + " a being of immense power.";
    }
}