import java.util.*;

class NumberConsole{
		public static int[][] numbers = new int[0][];
		public static int[] digitCount = new int[0];
		public static int number;
		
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
		
		public static int noOfDigits(int number){
			int count = 0;
			while(number > 0){
					number = number / 10;
					count++;
			}
			return count;
		}
		
		public static int[] extendDigitCount(int[] digitCount){
				int[] tempDigit = new int[digitCount.length + 1];
				
				for(int i = 0;i<digitCount.length;i++){
				tempDigit[i] = digitCount[i];	
				}
				digitCount = tempDigit;
				return digitCount;
		}
		
		//add a element
		public static int[] addRow(int[] row){
			int[] tempRow  = new int[row.length + 1];
			 for(int i = 0;i<row.length;i++){
				 tempRow[i] = row[i]; 
			}
			return tempRow;
		}
		
		public static void addNumber(int number){
				int count = noOfDigits(number);
				
				int row = -1;
				
				for(int i = 0;i<digitCount.length;i++){
					if(digitCount[i] == count){
						row = i;
					}
				}
				
			if(row == -1){
			digitCount = extendDigitCount(digitCount);
			digitCount[digitCount.length - 1] = count;
			
			numbers = extendNumbersArray(numbers);
			numbers[numbers.length -1] = new int[]{number};
			
			}else{
				numbers[row] = addRow(numbers[row]);
				
				numbers[row][numbers[row].length -1] = number;	
			}
		}

		public static void sortNumbersArray(){
			for(int i = numbers.length -1;i>=0;i--){
					for(int j= 0; j < i; j++){
						if(digitCount[j] > digitCount[j+1]){
								int[] tempNum = numbers[j];
								numbers[j] = numbers[j+1];
								numbers[j+1] = tempNum; 
								
								int tempDigit = digitCount[j];
								digitCount[j] = digitCount[j+1];
								digitCount[j+1] = tempDigit;
						}
					}
			}
			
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
				addNumber(number);
			}
			
		}
		
		//print
		System.out.println("===============================");
		System.out.println("Print Results (Insertion Order)");
		System.out.println("===============================");
		
			for(int i = 0;i<numbers.length;i++){
				System.out.print(digitCount[i] +" Digit: ");
					for(int j = 0; j<numbers[i].length;j++ ){
					System.out.print(numbers[i][j] + " ");	
					}
				System.out.println();
	
			}
			
		sortNumbersArray();
			
		System.out.println("===============================");
		System.out.println("Print Results After sorting");
		System.out.println("===============================");
		
		for(int i = 0;i<numbers.length;i++){
				System.out.print(digitCount[i] +" Digit: ");
					for(int j = 0; j<numbers[i].length;j++ ){
					System.out.print(numbers[i][j] + " ");	
					}
				System.out.println();
	
			}
				
			
		
	}
}

