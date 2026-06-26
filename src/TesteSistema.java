public class TesteSistema {
    public static void main(String[] args) {
        Professor professor = new Professor("Carlos Lima", "História", 12);
        Aluno aluno1 = new Aluno("Maria", "2024001", 8.5, professor);
        Aluno aluno2 = new Aluno("João", "2024002", 7.0, professor);

        Turma turma = new Turma("3A", 10, professor);
        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);

        if (turma.calcularMediaGeral() != 7.75) {
            throw new IllegalStateException("Média esperada 7.75");
        }

        if (turma.removerAluno("2024002") != true) {
            throw new IllegalStateException("Aluno não removido");
        }

        if (turma.calcularMediaGeral() != 8.5) {
            throw new IllegalStateException("Média esperada após remoção 8.5");
        }

        System.out.println("Teste concluído");
    }
}
