package winx;


public class Fada {
    protected String nome;
    protected String poder;
    protected String transformacao;
    protected int nivelMagico;

    public Fada(String nome, String poder, String transformacao, int nivelMagico) {
        this.nome = nome;
        this.poder = poder;
        this.transformacao = transformacao;
        this.nivelMagico = nivelMagico;
    }

    public void apresentar() {
        System.out.println("Eu sou " + nome + ", fada da " + poder + "!");
    }

   
    public void usarMagia() {
        System.out.println(nome + " lança um feitiço mágico de " + poder + "!");
    }

    public void treinarMagia() {
        nivelMagico += 10;
        System.out.println(nome + " treinou e agora tem nível mágico " + nivelMagico + "!");
    }
}
