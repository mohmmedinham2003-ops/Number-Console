import java.util.*;

class NumberConsole{
		public static int[][] numbers = new int[0][];
		public static int[] digits = new int[0];
		public static int number;
		
		public int digitCount(int number){
			int count = 0;
			while(number > 0){
					number = number / 10;
					count++;
			}
			return count;
		}
		
		//digit extend
		public static int[] extendDigitArray(int[] digits){
			int[] temp = new int[digits.length + 1];
			for(int i = 0;i<digits.length;i++){
					temp[i] = digits[i];
			}
			return temp;
		}
		
		//searching number
		public static boolean searchNumber(int[][] numbers,int number){
				for(int i = 0;i<numbers.length;i++){
						for(int j = 0;j<numbers[i].length;j++){
								if(numbers[i][j] == number){
										return true;
								}
						}
				}
				return false;
		}
		
		//extendNumbersArray
		public static int[][] extendNumbersArray(int[][] numbers){
			int[][] tempNumbersArray = new int[numbers.length + 1][];
			
			for(int i =  0;i<numbers.length;i++){
					tempNumbersArray[i] = numbers[i];
			}
			return tempNumbersArray;
		}
		
		public void removeDuplicate(){
			int[][] reDupAr = new int[0][];
			for(int i = 0; i<numbers.length; i++){
				for(int j = 0; j<numbers[i].length; j++){
						if(searchNumber(reDupAr, numbers[i][j])){
								continue;
						}
						reDupAr = extendNumbersArray(reDupAr);
						reDupAr[reDupAr.length - 1] = new int[]{numbers[i][j]};
				}
					
			}
				numbers = reDupAr;
		}
		
		
		
		

	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("====================");
		System.out.println("|  Number Console  |");
		System.out.println("====================");
		
		while(true){
			System.out.print("Input a positive integer (Press -1 to terminate) :");
			number = input.nextInt();
			if(number == -1){
					break;
			}else if(number <= 0){
					System.out.println("Invalid input, try again...");
			}else if(searchNumber(numbers, number)){
					System.out.println( number+" is duplicate, try again...");
			}else{
				numbers = extendNumbersArray(numbers);
				numbers[numbers.length - 1] = new int[]{number};
			}
			
		}
		
	

	}
}

