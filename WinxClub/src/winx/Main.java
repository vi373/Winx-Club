package winx;

public class Main {

	public static void main(String[] args) {
        Bloom bloom = new Bloom();
        Stella stella = new Stella();
        Flora flora = new Flora();
        Musa musa = new Musa();
        Tecna tecna = new Tecna();

        bloom.apresentar();
        bloom.liberarChamaDoDragao();

        stella.apresentar();
        stella.brilhar();

        flora.apresentar();
        flora.controlarPlantas();

        musa.apresentar();
        musa.tocarMelodiaMagica();

        tecna.apresentar();
        tecna.hackearSistema();
    }
}