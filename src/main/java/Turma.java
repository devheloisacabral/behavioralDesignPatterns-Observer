import java.util.Observable;

public class Turma extends Observable {
    private Integer ano;
    private String professor;
    private String nomeTurma;

    public Turma(Integer ano, String professor, String nomeTurma) {
        this.ano = ano;
        this.professor = professor;
        this.nomeTurma = nomeTurma;
    }

    public void cobrarMensalidade() {
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Turma{" +
                "ano=" + ano +
                ", professor=" + professor +
                ", nomeTurma='" + nomeTurma + '\'' +
                '}';
    }
}
