import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class AtletaTest {

    @Test
    void deveNotificarUmAtleta() {
        Turma turma = new Turma(2021, "Professor", "Iniciação");
        Atleta atleta = new Atleta("Atleta 1");
        atleta.matricular(turma);
        turma.cobrarMensalidade();
        assertEquals("Atleta 1, mensalidade cobrada na Turma{ano=2021, professor=Professor, nomeTurma='Iniciação'}", atleta.getUltimaNotificacao());
    }

    @Test
    void deveNotificarAlunos() {
        Turma turma = new Turma(2021, "Professor", "Iniciação");
        Atleta atleta1 = new Atleta("Atleta 1");
        Atleta atleta2 = new Atleta("Atleta 2");
        atleta1.matricular(turma);
        atleta2.matricular(turma);
        turma.cobrarMensalidade();
        assertEquals("Atleta 1, mensalidade cobrada na Turma{ano=2021, professor=Professor, nomeTurma='Iniciação'}", atleta1.getUltimaNotificacao());
        assertEquals("Atleta 2, mensalidade cobrada na Turma{ano=2021, professor=Professor, nomeTurma='Iniciação'}", atleta2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarAtleta() {
        Turma turma = new Turma(2021, "Professor", "Iniciação");
        Atleta atleta = new Atleta("Atleta 1");
        turma.cobrarMensalidade();
        assertNull(atleta.getUltimaNotificacao());
    }
}
