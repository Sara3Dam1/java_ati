public class Turma {
    private String nomeTurma;
    private Aluno[] alunos;
    private Professor professorResponsavel;
    private int capacidadeMaxima;
    private int quantidadeAlunos;

    public Turma(String nomeTurma, int capacidadeMaxima, Professor professorResponsavel) {
        setNomeTurma(nomeTurma);
        setCapacidadeMaxima(capacidadeMaxima);
        setProfessorResponsavel(professorResponsavel);
        this.alunos = new Aluno[capacidadeMaxima];
        this.quantidadeAlunos = 0;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        validarTexto(nomeTurma, "Nome da turma");
        this.nomeTurma = nomeTurma.trim();
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public Professor getProfessorResponsavel() {
        return professorResponsavel;
    }

    public void setProfessorResponsavel(Professor professorResponsavel) {
        if (professorResponsavel == null) {
            throw new IllegalArgumentException("A turma deve ter um professor responsável.");
        }
        this.professorResponsavel = professorResponsavel;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade máxima deve ser maior que zero.");
        }
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (quantidadeAlunos >= capacidadeMaxima) {
            throw new IllegalStateException("Capacidade máxima da turma atingida.");
        }
        alunos[quantidadeAlunos] = aluno;
        quantidadeAlunos++;
    }

    public boolean removerAluno(String matricula) {
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (alunos[i].getMatricula().equals(matricula)) {
                for (int j = i; j < quantidadeAlunos - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[quantidadeAlunos - 1] = null;
                quantidadeAlunos--;
                return true;
            }
        }
        return false;
    }

    public void listarAlunos() {
        if (quantidadeAlunos == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.println((i + 1) + " - " + alunos[i].getNome() + " (" + alunos[i].getMatricula() + ")");
        }
    }

    public double calcularMediaGeral() {
        if (quantidadeAlunos == 0) {
            return 0.0;
        }

        double soma = 0;
        for (int i = 0; i < quantidadeAlunos; i++) {
            soma += alunos[i].getNota();
        }
        return soma / quantidadeAlunos;
    }

    public void exibirInformacoes() {
        System.out.println("Turma: " + nomeTurma);
        System.out.println("Professor responsável:");
        professorResponsavel.exibir();
        System.out.println("Capacidade máxima: " + capacidadeMaxima);
        System.out.println("Quantidade de alunos: " + quantidadeAlunos);
        System.out.println("Alunos da turma:");
        listarAlunos();
        System.out.println("Média geral: " + calcularMediaGeral());
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode estar vazio.");
        }
    }
}
