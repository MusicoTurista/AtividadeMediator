package main;

public class TorreControle implements TorreMediator {
    private Aviao aviaoPousando;
    public TorreControle() {
        this.aviaoPousando = null;
    }
    public String solicitarPouso(Aviao aviao) {
        if (this.aviaoPousando != null) {
            return "Torre negou pouso para " + aviao.getNome();
        }
        this.aviaoPousando = aviao;
        return "Torre autorizou pouso para " + aviao.getNome();
    }
}
