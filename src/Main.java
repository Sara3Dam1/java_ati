public class Main {
    public static void main(String[] args) {
        try {
            Professor professor = new Professor("Ana Souza", "Matemática", 8);
            professor.exibir();

            System.out.println();
            professor.setAnosExperiencia(10);
            System.out.println("Atualização de experiência:");
            professor.exibir();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
