import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Treino {
    private final String nome;
    private final List<Exercicio> exercicios = new ArrayList<>();

    public Treino(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<Exercicio> getExercicios() {
        return Collections.unmodifiableList(exercicios);
    }

    public void adicionarExercicio(Exercicio exercicio) {
        exercicios.add(exercicio);
    }

    public void exibirFicha() {
        System.out.println("\n==================================");
        System.out.println("FICHA CADASTRADA " + nome);
        System.out.println("==================================");

        for (Exercicio e : exercicios) {
            System.out.println(" " + e.getNome() + " (" + e.getGrupoMuscular() + ")");
            System.out.println(" " + e.getSeries() + " séries de " + e.getReps()
                    + " repetições. Carga: " + e.getCarga() + "kg\n");
        }
    }
}