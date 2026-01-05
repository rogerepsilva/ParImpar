package imparpar;
import java.util.Scanner;

public class Imparpar {
	
	public static void main(String[] args) {
		String res = "S";
		while(res.equalsIgnoreCase("S")) {
			
			Scanner scan = new Scanner(System.in);
			int num1 = 0;
			System.out.println("Digite um número inteiro");
			num1 = scan.nextInt();
			System.out.println("O número que você digitou é o " + num1);
			
			if (num1%2 ==0) {
				System.out.println("O número é par.");
			} else {
				System.out.println("O número é impar.");
			}
			
			System.out.println("Deseja continuar? [S/N] ");
			res = scan.next();
			if (res.equalsIgnoreCase("N")) {
				System.out.println("Sistema encerrado, obrigado por jogar.");
				
			}
			
		}
	}

}
