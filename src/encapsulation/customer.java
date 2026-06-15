package encapsulation;

// POJO and model class
public class customer {
	
	@Override
	public String toString() {
		return "customer id=" + id + "\nname=" + name + "\nage=" + age + "\ncity=" + city;
	}
	//private variables
	private int id;
	private String name;
	private int age;
	private String city;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	
	
	
}
