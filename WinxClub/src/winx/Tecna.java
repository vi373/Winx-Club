package winx;

public class Tecna extends Fada {

    public Tecna() {
        super("Tecna", "Tecnologia ", "Harmonix", 92);
    }

    public void hackearSistema() {
        System.out.println("💻 Tecna invade o sistema do inimigo!");
    }

    public void criarCampoDeEnergia() {
        System.out.println("Tecna ativa um campo de energia digital para proteger as Winx!");
    }

    public void transformar() {
        System.out.println("Tecna entra em modo " + transformacao + " com algoritmos mágicos!");
    }
}
