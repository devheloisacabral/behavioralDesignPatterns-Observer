import java.util.Observable;
import java.util.Observer;

public class Atleta implements Observer {
    private String nome;
    private String ultimaNotificacao;

    public Atleta(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void matricular(Turma turma) {
        turma.addObserver(this);
    }

    public void update(Observable turma, Object arg1) {
        this.ultimaNotificacao = this.nome + ", mensalidade cobrada na " + turma.toString();
    }
}
