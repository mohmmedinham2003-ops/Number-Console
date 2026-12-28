import java.util.*;

class NumberConsole{
		public static int[][] numbers = new int[0][];
		public static int[] digits = new int[0];
		public static number;
		
		public int digitCount(int number){
			int count = 0;
			while(number == 0){
					number = number / 10;
					count++;
			}
			return count;
		}
		public static void extendDigitArray(int[] digits){
			int[] temp = new temp[digits.length + 1];
			for(int i = 0;i<digits.length;i++){
					temp[i] = digits[i];
			}
			digits = temp;
		}
		
		public static boolean seachNumber(int[][] numbers,int number){
				for(int i = 0;i<numbers.length;i++){
						if(numbers[i] == number){
								return true;
						}
				}
				return false;
		}
		
		public static int[][] extendNumbersArray(int[][] numbers){
			int[][] tempNumbersArray = new tempNumbersArray[numbers.length + 1][];
			
			for(int i =  0;i<numbers.length;i++){
					tempNumbersArray[i][] = numbers[i][];
			}
			return tempNumbersArray;
		}
		
		public boolean removeDuplicate(int[][] numbers,int number){
			int[][] reDupAr = new reDupAr[0][];
			for(int i = 0;i<numbers.length;i++){
					if(searchNumbersArray(numbers,number)){
						continue;	
					}
					reDupAr = extendNumbersArray(reDupAr);
					reDupAr[reDupAr.length - 1][] = numbers[i][]
					
			}
			numbers = reDupAr;
			
		}

	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("====================");
		System.out.println("|  Number Console  |");
		System.out.println("====================");
		
	

	}
}

