//csc321
*Lab4
*
// 
//
	import java.util.Scanner;

	public class Menu {
		public static void main(String[] args) {

			Scanner input = new Scanner(System.in);
			System.out.println("4 Menu");
			System.out.println("1. Joke");
			System.out.println("2. Funny");
			System.out.println("3. Game"); 
			System.out.println("4. End");

			int c = input.nextlnt();

			if (c == 1) {
			       System.out.println("This is a joke.");
			}
	 		
			if (c == 2) {
				System.out.println("This is a funny.");
			}
			if (c == 3) {
				System.out.println("This is a game.");
			}
			if (c == 4) {
				System.out.println("End."); 
			}
			
			input.close();
		}
	}	


