package Boletim;

import aluno.aluno;

import java.util.Locale;
import java.util.Scanner;

public class Boletim {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Locale.setDefault(Locale.US);
        aluno aluno = new aluno();

        System.out.print("Nome: ");
        aluno.nome= sc.nextLine();
        System.out.print("Nota 1: ");
        aluno.nota1 = sc.nextDouble();
        System.out.print("Nota 2: ");
        aluno.nota2= sc.nextDouble();
        System.out.print("Nota 3: ");
        aluno.nota3= sc.nextDouble();

        System.out.printf("Nota final: %.2f ",aluno.total());
        System.out.printf(aluno.result(),60-aluno.total());
    }
}
