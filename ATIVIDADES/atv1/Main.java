import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Ana Silva", "2023001", "Engenharia"));
        alunos.add(new Aluno("Carlos Souza", "2023002", "Direito"));
        alunos.add(new Aluno("Mariana Lima", "2023003", "Computação"));

        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }
}