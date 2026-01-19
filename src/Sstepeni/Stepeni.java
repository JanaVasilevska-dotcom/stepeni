package Sstepeni;

import java.util.Scanner;

public class Stepeni {
	public static void main(String[] args) {
	double c, f;
	Scanner tastatura= new Scanner (System.in);
	System.out.println("Vnesi Celzjusovi stepeni");
	c=tastatura.nextDouble();
	f=9*c/5+32;
	System.out.println(c+"Celzjusovi stepeni = "+f+" Farenhajtovi stepni");
	}

}
