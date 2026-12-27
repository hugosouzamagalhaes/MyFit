import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TreinoRepository {

    private Path caminho(String nome) {
        return Path.of(nome + ".txt");
    }

    public boolean existe(String nome) {
        return Files.exists(caminho(nome));
    }

    public void salvar(Treino treino) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(caminho(treino.getNome()), StandardCharsets.UTF_8)) {
            for (Exercicio e : treino.getExercicios()) {
                escritor.write(e.getNome() + ";" + e.getGrupoMuscular() + ";" + e.getSeries()
                        + ";" + e.getReps() + ";" + e.getCarga());
                escritor.newLine();
            }
        }
    }

    public Treino carregar(String nome) throws IOException {
        Treino treino = new Treino(nome);
        for (String linha : Files.readAllLines(caminho(nome), StandardCharsets.UTF_8)) {
            String[] d = linha.split(";");
            if (d.length == 5) {
                treino.adicionarExercicio(new Exercicio(d[0], d[1],
                        Integer.parseInt(d[2]), Integer.parseInt(d[3]), Double.parseDouble(d[4])));
            }
        }
        return treino;
    }
}