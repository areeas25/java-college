package constructor;

public class user {
	//instance variable
	String username;
	String password;
	
	//----------------default constructor------------------
	
//	user(){
	//	username = "admin";
		//password = "1234";
	//}
	
	//-------------parameterized constructor------------
	user(String n, String psw){
		username = n;
		password = psw;
	}
	
	/*this keyword
	 * 
	 *  we can use this keyword as :
	 *  a. to call instance variables\
	 *  b. to call instance methods
	 *  c. to call constructors
	 * 
	 */
	void printUser() {
		System.out.println("Username = "+username);
		System.out.println("Password = "+password);
	}
	
	public static void main(String[] args) {
		user u1 = new user("Hari", "999");
		u1.printUser();
		
	}
}
