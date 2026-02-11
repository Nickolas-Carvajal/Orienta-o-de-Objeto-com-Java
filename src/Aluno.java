import java.util.Scanner;

public class Aluno {
    //atributos ou propriedades ou variáveis de instância(= objeto)
    String nome;
    String curso;
    int rm;
    double nota1;
    double nota2;

    public double calcularMedia(){
    double media = (nota1 + nota2) / 2;
    return media;
    }
    public String status(){
        if (calcularMedia() >= 6){
            return "Aprovado";
        }
        return "Reprovado";
    }

    public void imprimir(){
        System.out.println("RM: " + rm);
        System.out.println("Nome: " + nome);
        System.out.println("Curso: " + curso);
        System.out.println("Nota1: " + nota1);
        System.out.println("Nota2: " + nota2);
    }
}
