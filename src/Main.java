import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> a = new HashSet<>();
        Set<Integer> b = new HashSet<>();
        Set<Integer> c = new HashSet<>();

        System.out.print("Quantos aluno fazem parte da turma A: ");
        int numberA = sc.nextInt();
        for (int i = 0; i < numberA; i++){
            System.out.print("Matricula:");
            int number = sc.nextInt();
            a.add(number);
        }
        System.out.print("Quantos aluno fazem parte da turma B: ");
        int numberB = sc.nextInt();
        for (int i = 0; i < numberB; i++){
            System.out.print("Matricula:");
            int number = sc.nextInt();
            b.add(number);
        }
        System.out.print("Quantos aluno fazem parte da turma C: ");
        int numberC = sc.nextInt();
        for (int i = 0; i < numberC; i++){
            System.out.print("Matricula:");
            int number = sc.nextInt();
            c.add(number);
        }

        Set<Integer> total = new HashSet<>(a);
        total.addAll(b);
        total.addAll(c);
        System.out.println("Numero total de alunos é: " + total.size());
    }
}