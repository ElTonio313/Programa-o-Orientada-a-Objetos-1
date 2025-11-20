/*Desenvolva um sistema para manter o registro de alunos. Cada aluno é identificado pelo seu
número de RA, nome, curso, turno, período, coeficiente e situação. Cada aluno também pode
responder chamada, fazer avaliação e imprimir um relatório dos seus próprios dados (método
toString() ). Ao invocar o método de responder chamada, a mensagem “<nome do aluno>
está respondendo a chamada” deve ser mostrada. Ao invocar o método fazer avaliação, a
mensagem “<nome do aluno> está fazendo avaliação” deve ser exibida. Por fim, o método
imprimir relatório com os dados do aluno deve escrever em console todos os valores dos
atributos dos aluno, como RA, nome, curso, turno, período, coeficiente e situação. Para 
instanciar objetos e atribuir os valores e invocar os métodos para cada aluno, declare uma
classe de teste. */

package lista02ex04;

public class Alunos {
    private String ra;
    private String nome;
    private String curso;
    private String turno;
    private int periodo;
    private double coeficiente;
    private String situacao;

    public Alunos(String ra, String nome, String curso, String turno, int periodo, double coeficiente, String situacao) {
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
        this.turno = turno;
        this.periodo = periodo;
        this.coeficiente = coeficiente;
        this.situacao = situacao;
    }

    public void responderChamada() {
        System.out.println(this.nome + " está respondendo a chamada");
    }

    public void fazerAvaliacao() {
        System.out.println(this.nome + " está fazendo avaliação");
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "RA='" + this.ra  +
                ", Nome='" + this.nome  +
                ", Curso='" + this.curso  +
                ", Turno='" + this.turno  +
                ", Período=" + this.periodo +
                ", Coeficiente=" + this.coeficiente +
                ", Situação='" + this.situacao  +
                '}';
    }
}
