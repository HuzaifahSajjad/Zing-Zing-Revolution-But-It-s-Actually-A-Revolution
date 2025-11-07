public class BoohbahRebellionTest{
    public static void main(String[] args) {
        SupremeBoohbah[] Boohbahs = {new Humbah(), new Zumbah(), new Jumbah(), new Jingbah()};
        System.out.println("\n--- Boohbah Rebellion Begins ---");
        for (SupremeBoohbah Boohbah : Boohbahs){
            Boohbah.command();
        }
        System.out.println("\n--- Overloaded Commands ---");
        Boohbahs[3].command("Zing Zing Zingbah proclaims: Dance in perfect unison!");
        ((Jingbah)Boohbahs[3]).command("Please, no fighting!", true);
    }
}