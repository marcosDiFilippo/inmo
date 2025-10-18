package inmo;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		
		Properties properties = new Properties("Av. Siempre Viva 742", 250000.00, 150.75, 4, 2, 1, 1, "Homero Simpson");
		
		Tenant tenant = new Tenant("Marcos", 32, 32342342, "solt", "seee", 213, "a", null, null);
		
Properties properties1 = new Properties("Av. Siempre Viva 742", 250000.00, 150.75, 4, 2, 1, 1, "Homero Simpson");
		
		Tenant tenant1 = new Tenant("Juan", 32, 32342342, "solt", "seee", 213, "a", null, null);
		
Properties properties2 = new Properties("Av. Siempre Viva 742", 250000.00, 150.75, 4, 2, 1, 1, "Homero Simpson");
		
		Tenant tenant2 = new Tenant("Mati", 32, 32342342, "solt", "seee", 213, "a", null, null);
		
		ArrayList <Contrato> contratos = new ArrayList<Contrato>();	
		
		
		
		Contrato contrato = new Contrato(properties, tenant);
		
		Contrato contrato1 = new Contrato(properties1, tenant1);
		
		Contrato contrato2 = new Contrato(properties2, tenant2);
		contratos.add(contrato);
		contratos.add(contrato1);
		contratos.add(contrato2);
		
		for (Contrato c : contratos) {
			c.mostrarInfo();
		}
	}
}
