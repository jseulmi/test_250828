package exam;

import java.util.Random;

public class exam {
	public static void main(String[] args) {
		int[][] intArray = new int[3][4];
		Random rand = new Random();
		int sum = 0;
		
		for (int i = 0; i < intArray.length; i++) {
			for (int j = 0; j < intArray[i].length; j++) {
				intArray[i][j] = rand.nextInt(10);
				System.out.print(intArray[i][j]+"    ");
				sum += intArray[i][j];
			}
			System.out.println();
		}
		System.out.println("합은 "+sum);
	}
}