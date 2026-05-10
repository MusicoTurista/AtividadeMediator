package main;

public class Aviao {
    private String nome;
    private TorreMediator torre;

    public Aviao(String nome, TorreMediator torre) {
        this.nome = nome;
        this.torre = torre;
    }

    public String getNome() {
        return nome;
    }

    public String pousar() {
        return torre.solicitarPouso(this);
    }
}
