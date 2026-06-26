public class Professor {
    private String nome;
    private String disciplina;
    private int anosExperiencia;

    public Professor(String nome, String disciplina, int anosExperiencia) {
        setNome(nome);
        setDisciplina(disciplina);
        setAnosExperiencia(anosExperiencia);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome.trim();
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        validarDisciplina(disciplina);
        this.disciplina = disciplina.trim();
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia < 0) {
            throw new IllegalArgumentException("Anos de experiência não podem ser negativos.");
        }
        this.anosExperiencia = anosExperiencia;
    }

    public void exibir() {
        System.out.println("Professor: " + nome);
        System.out.println("Disciplina: " + disciplina);
        System.out.println("Anos de experiência: " + anosExperiencia);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode estar vazio.");
        }
    }

    private void validarDisciplina(String disciplina) {
        if (disciplina == null || disciplina.trim().isEmpty()) {
            throw new IllegalArgumentException("Disciplina não pode estar vazia.");
        }
    }
}
