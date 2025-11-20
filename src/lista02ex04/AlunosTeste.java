package lista02ex04;

public class AlunosTeste {
    public static void main(String[] args) {
        Alunos aluno1 = new Alunos("12345", "João Silva", "Engenharia", "Manhã", 3, 8.5, "Ativo");
        Alunos aluno2 = new Alunos("67890", "Maria Oliveira", "Medicina", "Tarde", 5, 9.2, "Ativo");

        aluno1.responderChamada();
        aluno1.fazerAvaliacao();
        System.out.println(aluno1.toString());

        aluno2.responderChamada();
        aluno2.fazerAvaliacao();
        System.out.println(aluno2.toString());
    }
}
