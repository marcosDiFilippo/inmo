package inmo;

import javax.swing.JOptionPane;

public class Contrato implements Informable {
	
	Properties properties;
	Tenant tenant;
	
	public Contrato(Properties properties, Tenant tenant) {
		this.properties = properties;
		this.tenant = tenant;
	}
	
	@Override
	public void mostrarInfo() {
		JOptionPane.showMessageDialog(null, properties.mostrarInfoPropertie() + "\n" + tenant.mostrarInfoTenant());
	}
}
