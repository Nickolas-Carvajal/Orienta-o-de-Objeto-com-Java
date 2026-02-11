import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //double media;
        Aluno aluno = new Aluno();
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o nome do aluno --> ");
        aluno.nome = sc.next();

        System.out.println("Insira o curso do aluno --> ");
        aluno.curso= sc.next();

        System.out.println("Insira o rm do aluno --> ");
        aluno.rm = sc.nextInt();

        System.out.println("Dados do Aluno");
        System.out.println("Nome:" + aluno.nome);
        System.out.println("Curso:" + aluno.curso);
        System.out.println("RM:" + aluno.rm);

        System.out.println("Nota 1 --> ");
        aluno.nota1 = sc.nextDouble();
        System.out.println("Nota 2 --> ");
        aluno.nota2 = sc.nextDouble();

        System.out.println("Média do aluno --> " + aluno.calcularMedia());
        System.out.println(aluno.status());
        System.out.println();
        aluno.imprimir();
    }
}
