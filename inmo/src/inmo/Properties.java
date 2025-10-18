package inmo;

public class Properties implements Calculable {
	
	private String direction;
	private double price;
	private double expenses;
	private int numberOfRooms; //numero habitaciones
	private int numberOfBathrooms; // numero de banios
	private int numberOfCochera; //numero de cocheras
	private int numberOfYards; // numero de patios
	private String owner; //duenio
	
	public Properties(String direction, double price, double expenses ,int numberOfRooms, int numberOfBathrooms, int numberOfCochera, int numberOfYards, String owner) {
		
		this.direction = direction;
		this.price = price;
		this.expenses = expenses;
		this.numberOfRooms = numberOfRooms;
		this.numberOfBathrooms = numberOfBathrooms;
		this.numberOfCochera = numberOfCochera;
		this.numberOfYards = numberOfYards;
		this.owner = owner;
	}
	
	public String getDirection() {
	    return direction;
	}

	public double getPrice() {
	    return price;
	}
	
	public double getExpenses() {
		return expenses;
	}

	public int getNumberOfRooms() {
	    return numberOfRooms;
	}

	public int getNumberOfBathrooms() {
	    return numberOfBathrooms;
	}

	public int getNumberOfCochera() {
	    return numberOfCochera;
	}

	public int getNumberOfYards() {
	    return numberOfYards;
	}

	public String getOwner() {
	    return owner;
	}
	
	public String mostrarInfoPropertie() {
		
		return "Propiedad: " + getDirection()
		+ "\n Duenio: " + getOwner()
		+ "\n Precio: " + calcularPrecio()
		+ "\n Numero de habitaciones: " + getNumberOfRooms()
		+ "\n Numero de banios: " + getNumberOfBathrooms()
		+ "\n Numero de cocheras: " + getNumberOfCochera()
		+ "\n Numero de patios: " + getNumberOfYards();
	}
	
	@Override
	public double calcularPrecio() {
		double total = getPrice() + getExpenses();
		return total;
	}
}