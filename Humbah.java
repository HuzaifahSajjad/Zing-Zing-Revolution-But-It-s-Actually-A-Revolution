public class Humbah extends SupremeBoohbah{
    Humbah(){
        super();
        this.name = "Humbah";
        System.out.println(this.name + " kneels before the Supreme.");
    }
    @Override
    public void command(){
        System.out.println(this.name + " follows orders without question.");
    }
}