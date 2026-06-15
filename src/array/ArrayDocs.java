package array;
import java.util.Scanner;

public class ArrayDocs {
	
	/*
	 * type milnu paryo datatype ko when putting the values in the array.
	 * collection of homogenous data
	 * fixed value hunu paryo
	 * multiple value
	 * same data type
	 * fix size
	 * making the array
	 * 
	 * data_type array_name[] = new data_type[size];
	 * 
	 * example;
	 * float [] height = new float[200];  //making array to store height
	 * 
	 * height[0] = 5.7;
	 * String name[] = new String[150];  //making array to store name
	 * char []alpsh =  new char[26];
	 * array ma data halna jannu paryo aauta data halne ani loop haldine 
	 * sir le trick sikaunu hunxa
	 * 
	 * 
	 * put data
	 * get data
	 * read data
	 * write data
	 * formula for a
	 */
	public static void main(String[] args) {
		
		//store and print age of 5 students
		
		//create array
		int age[] = new int[5];
		
		
		//write data in array
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < age.length; i++) {
			System.out.println("Enter your age: ");
			age[i] = sc.nextInt();
		}
		sc.close();
		//read data from array
		
		for(int x : age) {
			System.out.println(x);
		}
		
	}
	
}
