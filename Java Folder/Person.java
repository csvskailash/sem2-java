public class Person {
	int age;
	String name;
	float weight;
	float height;
	String nation;
	
	public Person() {
	this.nation = "India";
	System.out.println(this.nation);
	}
	


	public static void main (String[] args) {

	Person p1 = new Person(); 
p1.age = 10; 
p1.height = 10.0f; 
p1.weight = 20.0f; 
p1.name = "P1Name";
System.out.println(p1.name); 

	Person p2 = new Person();
p2.age = 10; 
p2.height = 10.0f; 
p2.weight = 20.0f; 
p2.name = "P2Name";
System.out.println(p2.name); 
	Person p3 = new Person();
	Person p4 = new Person();

       }

}