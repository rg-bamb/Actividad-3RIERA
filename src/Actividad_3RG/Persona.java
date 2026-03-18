package Actividad_3RG;

public class Persona {
	String name;
	String surname;
	String id;
	int age = 0;
	boolean married = false;

	// VACIO
	public Persona() {
	}

    //CON PARAMETROS
	public Persona(String name, String surname, String id, int age) {
		this.name = name;
		this.surname = surname;
		this.id = id;
		this.age = age;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public boolean isMarried() {
		return married;
	}

	public void setMarried(boolean married) {
		this.married = married;
	}
	
	
}
