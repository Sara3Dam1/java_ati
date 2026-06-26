public class Aluno {
    private String nome;
    private String matricula;
    private double nota;
    private Professor professorResponsavel;

    public Aluno(String nome, String matricula, double nota, Professor professorResponsavel) {
        setNome(nome);
        setMatricula(matricula);
        setNota(nota);
        setProfessor(professorResponsavel);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarTexto(nome, "Nome");
        this.nome = nome.trim();
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        validarTexto(matricula, "Matrícula");
        this.matricula = matricula.trim();
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        this.nota = nota;
    }

    public Professor getProfessor() {
        return professorResponsavel;
    }

    public void setProfessor(Professor professorResponsavel) {
        if (professorResponsavel == null) {
            throw new IllegalArgumentException("O aluno deve ter um professor responsável.");
        }
        this.professorResponsavel = professorResponsavel;
    }

    public void exibir() {
        System.out.println("Aluno: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota: " + nota);
        System.out.println("Professor responsável:");
        if (professorResponsavel != null) {
            professorResponsavel.exibir();
        } else {
            System.out.println("Nenhum professor associado.");
        }
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode estar vazio.");
        }
    }
}
