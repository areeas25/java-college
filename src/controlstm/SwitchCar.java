package controlstm;

public class SwitchCar {
	
	public static void main(String[] args) {
		
		//BUS,BIKE,CAR,VAN
		String vname = "bus";
		vname = vname.toUpperCase();
		int cp = 0;
		
		switch(vname) {
		
		case "BUS":
			cp = 80;
			break;
			
		case "BIKE":
			cp = 2;
			break;
			
		case "VAN":
			cp = 8;
			break;
			
		case "CAR":
			cp = 5;
			break;
			
		default:
			System.out.println("Invalid input");
		}
		
		System.out.println("Total Capacity: "+cp);
		}
		}
		
	

