package ud07.electricadecadiz;

public class PruebaElectrica {
    public static void main(String[] args) {
        Electrica compania = new Electrica();
     
        Cliente clienteBasico = new Cliente("11111111A", 3.0);
        ClientePaneles clientePaneles = new ClientePaneles("22222222B", 5.0);
        ClienteSmart clienteSmart = new ClienteSmart("33333333C", 4.0, 10.0);
        
        clienteBasico.actualizarEnergiaConsumida(150);
        clientePaneles.actualizarEnergiaConsumida(200);
        clientePaneles.actualizarEnergiaInyectada(50);
        clienteSmart.actualizarEnergiaConsumida(180);
        
        compania.agregaCliente(clienteBasico);
        compania.agregaCliente(clientePaneles);
        compania.agregaCliente(clienteSmart);
        
        System.out.println("Cantidad de clientes con paneles: " 
                + compania.cantidadClientesPaneles());

        System.out.println("Facturación total: " 
                + compania.getFacturacionTotal());
    }
}
