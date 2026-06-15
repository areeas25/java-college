package controlstm;

public class Switch {
	
	public static void main(String[] args) {
		
		int day = 3;
		
		String result = null;
		
		switch(day) {
			
		case 1 :
			result = "Sunday";
			System.out.println("Sunday");
			break;
		case 2 :
			result = "Monday";
			System.out.println("Monday");
			break;
		case 3 :
			result = "Tuesday";
			System.out.println("Tuesday");
			break;
		case 4 :
			result = "Wednesday";
			System.out.println("Wednesday");
			break;
		case 5 :
			result = "Thursday";
			System.out.println("Thursday");
			break;
		case 6 :
			result = "Friday";
			System.out.println("Friday");
			break;
		case 7 :
			result = "Saturday";
			System.out.println("Saturday");
			break;
			
			default :
				System.out.println("Invalid Input");
		}
		
		System.out.println("Today is "+result);
		
		
	}
}
