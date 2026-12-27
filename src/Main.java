import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final TreinoRepository repository = new TreinoRepository();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean rodando = true;
        System.out.println("Bem-vindo ao MyFit");

        while (rodando) {
            System.out.println("\nMenu Principal ");
            System.out.println(" 1. Criar novo treino ");
            System.out.println(" 2. Acessar treino criado ");
            System.out.println(" 3. Sair ");
            int opcao = lerInteiro(scanner, "Escolha uma opção:", 1);

            switch (opcao) {
                case 1:
                    Treino meuTreino = criarTreino(scanner);
                    String continuar = "s";
                    while (continuar.equalsIgnoreCase("s")) {
                        meuTreino.adicionarExercicio(criarExercicio(scanner));
                        System.out.println("-> Exercício adicionado com sucesso!\n");
                        System.out.println("Deseja adicionar outro exercício neste treino? (s/n)");
                        continuar = scanner.nextLine().trim();
                    }
                    meuTreino.exibirFicha();
                    try {
                        repository.salvar(meuTreino);
                        System.out.println("Treino salvo com sucesso!");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar o treino: " + e.getMessage());
                    }
                    break;
                case 2:
                    String nomeTreino = lerTexto(scanner, "Digite o nome do treino que deseja acessar:");
                    if (!repository.existe(nomeTreino)) {
                        System.out.println("Treino não encontrado.");
                        break;
                    }
                    try {
                        repository.carregar(nomeTreino).exibirFicha();
                    } catch (IOException | NumberFormatException e) {
                        System.out.println("Erro ao ler o treino: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println(" Fechando o MyFit... ");
                    rodando = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    public static Treino criarTreino(Scanner scanner) {
        System.out.println("--- Criação de Treino ---");
        while (true) {
            String nome = lerTexto(scanner, "Digite o nome do treino (ex: Treino A - Peito e Tríceps):");
            if (nome.matches(".*[\\\\/:*?\"<>|].*")) {
                System.out.println("O nome não pode ter \\ / : * ? \" < > |");
                continue;
            }
            if (repository.existe(nome)) {
                System.out.println("Esse treino já existe. Substituir? (s/n)");
                if (!scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    continue;
                }
            }
            return new Treino(nome);
        }
    }

    public static Exercicio criarExercicio(Scanner scanner) {
        System.out.println("\n--- Novo Exercício ---");
        String grupoMuscular = lerTexto(scanner, "Digite o grupo muscular:");
        String nome = lerTexto(scanner, "Digite o nome do exercício:");
        int series = lerInteiro(scanner, "Digite o número de séries:", 1);
        int reps = lerInteiro(scanner, "Digite o número de repetições:", 1);
        double carga = lerCarga(scanner);
        return new Exercicio(nome, grupoMuscular, series, reps, carga);
    }

    public static int lerInteiro(Scanner scanner, String mensagem, int minimo) {
        while (true) {
            System.out.println(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo) return valor;
            } catch (NumberFormatException e) {
                // não é um número inteiro
            }
            System.out.println("Valor inválido. Tente novamente.");
        }
    }

    public static double lerCarga(Scanner scanner) {
        while (true) {
            System.out.println("Digite a carga em kg:");
            try {
                String texto = scanner.nextLine().trim().replace(',', '.');
                double valor = Double.parseDouble(texto);
                if (valor >= 0 && Double.isFinite(valor)) return valor;
            } catch (NumberFormatException e) {
                // não é um número
            }
            System.out.println("Valor inválido. Tente novamente.");
        }
    }

    public static String lerTexto(Scanner scanner, String mensagem) {
        while (true) {
            System.out.println(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty() && !texto.contains(";")) return texto;
            System.out.println("Não deixe vazio nem use ';'.");
        }
    }
}