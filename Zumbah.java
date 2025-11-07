public class Zumbah extends SupremeBoohbah{
    Zumbah(){
        super();
        this.name = "Zumbah";
        System.out.println(this.name + " pretends to obey but plots quietly.");
    }
    @Override
    public void command(){
        System.out.println(this.name + " mimics obedience but starts a secret dance party!");
    }
}