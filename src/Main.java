  import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Scanner sct = new Scanner(System.in);
		Calculator c = new Calculator();
		
		System.out.print("Inter First Number: ");
		int a = scn.nextInt();
		
		System.out.print("Inter Second Number: ");
		int b = scn.nextInt();
		
		System.out.print("Inter Operator: ");
		String z = sct.nextLine();
		
		switch(z){
			case "+" : System.out.println(c.add(a,b));
				break;
			case "*":
				System.out.println(c.mul(a, b));
				break;
			case "/":
				System.out.println(c.div(a, b));
				break;
			case "-":
				System.out.println(c.sub(a,b));
				break;
			
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	

}
