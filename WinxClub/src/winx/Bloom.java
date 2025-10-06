package winx;

public class Bloom extends Fada {

    public Bloom() {
        super("Bloom", "Chama do Dragão", "Enchantix", 95);
    }

    public void liberarChamaDoDragao() {
        System.out.println("🔥 Bloom invoca a chama do Dragão!");
    }

    public void transformar() {
        System.out.println("Bloom se transforma em sua forma " + transformacao + "!");
    }

    public void protegerAmigas() {
        System.out.println("Bloom cria uma barreira flamejante para proteger as Winx!");
    }
}
