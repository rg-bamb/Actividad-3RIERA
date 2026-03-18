package Actividad_3RG;

public class Main {

	public static void main(String[] args) {

		Persona persona1 = new Persona();
		Persona persona2 = new Persona();
		Persona persona3 = new Persona();
		Persona persona4 = new Persona("Juana", "perez", "49.093.190", 18);

		persona1.setName("Brian");
		persona1.setSurname("River");
		persona1.setId("94.654.361");
		persona1.setAge(18);

		persona2.setName("Agustin");
		persona2.setSurname("Valdez");
		persona2.setId("49.008.066");
		persona2.setAge(18);

		persona3.setName("Jazmin");
		persona3.setSurname("Palma");
		persona3.setId("49.006.411");
		persona3.setAge(17);

		
		System.out.println(persona1.getName());
		System.out.println(persona1.getSurname());
		System.out.println(persona1.getId());
		System.out.println(persona1.getAge());

		System.out.println(persona2.getName());
		System.out.println(persona2.getSurname());
		System.out.println(persona2.getId());
		System.out.println(persona2.getAge());

		System.out.println(persona3.getName());
		System.out.println(persona3.getSurname());
		System.out.println(persona3.getId());
		System.out.println(persona3.getAge());

		System.out.println(persona4.getName());
		System.out.println(persona4.getSurname());
		System.out.println(persona4.getId());
		System.out.println(persona4.getAge());
	}
}