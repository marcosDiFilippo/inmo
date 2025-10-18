package inmo;

public class Tenant {
	//Tenant - Locatario en ingles
	
	private String name;
	private int age;
	private int dni;
	private double salary; //sueldo
	private String maritalStatus; // estado civil
	private String range;
	private String direction;
	private String entryDate; //fecha de entrada (entry)
	private String expirationDate; //fecha de vencimiento (expiration)
	
	public Tenant(String name, int age, int dni, String maritalStatus, String range, double salary, String direction, String entryDate, String expirationDate) {
		
		this.name = name;
		this.age = age;
		this.dni = dni;
		this.maritalStatus = maritalStatus;
		this.range = range;
		this.salary = salary;
		this.direction = direction;
		this.entryDate = entryDate;
		this.expirationDate = expirationDate;
	}
	
	public String getName() {
	    return name;
	}

	public int getAge() {
	    return age;
	}

	public int getDni() {
	    return dni;
	}

	public double getSalary() {
	    return salary;
	}

	public String getMaritalStatus() {
	    return maritalStatus;
	}

	public String getRange() {
	    return range;
	}

	public String getDirection() {
	    return direction;
	}

	public String getEntryDate() {
	    return entryDate;
	}

	public String getExpirationDate() {
	    return expirationDate;
	}
	
	public String mostrarInfoTenant() {
		
		return "Nombre: " + getName()
		+"\n Edad: " + getAge()
		+"\n Dni: " + getDni()
		+"\n Salario: " + getSalary()
		+"\n Estado Civil: " + getMaritalStatus()
		+"\n Trabajo: " + getRange()
		+"\n Fecha De Entrada: " + getEntryDate()
		+"\n Fecha De Salida: " + getExpirationDate();
	}
}
