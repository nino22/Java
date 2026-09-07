package application;

import java.util.Iterator;
import java.util.Scanner;
import java.math.*;
public class Program {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int g = 2;
		String piramede = "";
	
		if (a % 2 != 0 && a >= 2) {
			System.out.println("Não foi possível fazer a piramede com ponta grossa, digite com um numero par e maior que 2");
		} else {

			int v = 1;
			double b = a;
			for (Double i =  b; i > 0; i-=2) {
				if (i != 2) {
					for (int j = 0; j < Math.round((i/2)-1); j++) {
						piramede+=" ";
					}					
				} 
				for (int j = 0; j < g; j++) {
					piramede+="#";
				}
				piramede+="\n";
				g+=2;
				v+=1;
			}
			
			
			System.out.println(piramede);	
		}
		
		
	}

}
