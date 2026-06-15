package encapsulation;

public class test {
	
	public static void main (String[] args) {
		
		customer c = new customer();
		
		c.setId(15);
		c.setName("Saeera Maharjan");
		c.setAge(18);
		c.setCity("Kathmandu");
		
		System.out.println(c);
			
		System.out.println("Id = "+c.getId());
		System.out.println("Name = "+c.getName());
		System.out.println("Age = "+c.getAge());
		System.out.println("City = "+c.getCity());
	}
}
