package winx;

public class Stella extends Fada {

    public Stella() {
        super("Stella", "Sol Reluzente", "Charmix", 90);
    }

    public void brilhar() {
        System.out.println("☀️ Stella lança um feixe de luz solar!");
    }

    public void transformar() {
        System.out.println("Stella ativa sua transformação " + transformacao + " com muito estilo!");
    }

    public void criarEscudoLuz() {
        System.out.println("Stella cria um escudo de luz radiante para defender suas amigas!");
    }
}
