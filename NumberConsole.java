import java.util.*;

class NumberConsole{
				int number = 0;
				public int digitCount(int number){
				int count = 0;
				
				while(number >0){
						number = number / 10;
						count++;
				}
				return count;
				
			}

		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
			System.out.println("====================");
			System.out.println("|  Number Console  |");
			System.out.println("====================");
	
			}
		}

