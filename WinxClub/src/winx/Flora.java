package winx;

public class Flora extends Fada {

    public Flora() {
        super("Flora", "Natureza", "Bloomix", 88);
    }

    public void controlarPlantas() {
        System.out.println("🌸 Flora faz as plantas crescerem para atacar o inimigo!");
    }

    public void curar() {
        System.out.println("Flora usa a energia da natureza para curar suas amigas.");
    }

    public void transformar() {
        System.out.println("Flora se transforma na fada " + transformacao + "!");
    }
}
