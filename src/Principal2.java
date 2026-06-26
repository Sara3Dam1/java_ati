import java.util.Scanner;

public class Principal2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Cadastro de Professor ===");
        System.out.print("Nome do professor: ");
        String nomeProfessor = scanner.nextLine();
        System.out.print("Disciplina: ");
        String disciplina = scanner.nextLine();
        System.out.print("Anos de experiência: ");
        int anosExperiencia = scanner.nextInt();
        scanner.nextLine();

        Professor professor = new Professor(nomeProfessor, disciplina, anosExperiencia);

        System.out.println("\n=== Cadastro de Alunos ===");
        Aluno[] alunos = new Aluno[3];

        for (int i = 0; i < alunos.length; i++) {
            System.out.println("\nAluno " + (i + 1));
            System.out.print("Nome: ");
            String nomeAluno = scanner.nextLine();
            System.out.print("Matrícula: ");
            String matricula = scanner.nextLine();
            System.out.print("Nota: ");
            double nota = scanner.nextDouble();
            scanner.nextLine();

            Aluno aluno = new Aluno(nomeAluno, matricula, nota, professor);
            alunos[i] = aluno;
        }

        System.out.println("\n=== Cadastro da Turma ===");
        System.out.print("Nome da turma: ");
        String nomeTurma = scanner.nextLine();
        System.out.print("Capacidade máxima: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine();

        Turma turma = new Turma(nomeTurma, capacidade, professor);

        for (int i = 0; i < alunos.length; i++) {
            turma.adicionarAluno(alunos[i]);
        }

        System.out.println("\n=== Dados completos da turma ===");
        turma.exibirInformacoes();

        System.out.println("\n=== Remoção de aluno ===");
        System.out.print("Informe a matrícula do aluno a remover: ");
        String matriculaRemover = scanner.nextLine();

        boolean removido = turma.removerAluno(matriculaRemover);
        if (removido) {
            System.out.println("Aluno removido com sucesso!");
        } else {
            System.out.println("Aluno não encontrado.");
        }

        System.out.println("\n=== Turma após a remoção ===");
        turma.exibirInformacoes();

        scanner.close();
    }
}
