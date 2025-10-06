package winx;

public class Musa extends Fada {

    public Musa() {
        super("Musa", "Música ", "Sirenix", 85);
    }

    public void tocarMelodiaMagica() {
        System.out.println("🎵 Musa toca uma melodia mágica que enfraquece o inimigo!");
    }

    public void aumentarVolume() {
        System.out.println("Musa cria ondas sonoras poderosas!");
    }

    public void transformar() {
        System.out.println("Musa ativa sua transformação " + transformacao + "!");
    }
}

