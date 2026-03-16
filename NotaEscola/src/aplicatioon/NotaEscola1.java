// FELIPE GUEDES 
// PROGRAMA QUE VERIFICA NOTA DE ALUNO E VERIFICA SE ELE PASSOU OU REPROVOU.
package aplicatioon;

import java.util.Locale;
import java.util.Scanner;

import entities.Nota1;

public class NotaEscola1 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Nota1 student = new Nota1();
		System.out.printf("Name: ");
		student.name = sc.nextLine();
		System.out.printf("Grade1: ");
		student.grade1 = sc.nextDouble();
		System.out.printf("Grade2: ");
		student.grade2 = sc.nextDouble();
		System.out.printf("Grade3: ");
		student.grade3 = sc.nextDouble();
		
		System.out.printf("FINAL GRADE: %.2f%n", student.finalGrade());
		
		if (student.finalGrade() < 60.0) {
			System.out.println("FAILED");
			System.out.printf("MISSING %.2f POINTS%n", student.missingPoints());
		} else {
			System.out.println("PASS");
		}
		sc.close();
	}
}