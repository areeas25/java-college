package inhheritance;

public class Programmer extends Employee{
	
	String proLang;      
	String project;
	int bonus;
	
	void print( ) {      //parents ma ra child ma aautai method ko naam xa so super is called to specify that the child is calling the parent class ma bhayeko method with the same name
		super.print();  //super represents parents object in another class
		System.out.println("ProLanguage = "+proLang);
		System.out.println("Project = "+project);
		System.out.println("Bonus = "+bonus);
	}
}
