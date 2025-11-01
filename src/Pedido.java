public class Pedido {
    private EstadoDoPedido estadoAtual;
    private String id;
    
    public Pedido(String id) {
        this.id = id;
        this.estadoAtual = new PedidoNovo(); 
    }
    
    public void pagar() {
        System.out.println("\nTentando pagar pedido " + id + "...");
        estadoAtual.pagar(this);
    }
    
    public void enviar() {
        System.out.println("\nTentando enviar pedido " + id + "...");
        estadoAtual.enviar(this);
    }
    
    public void entregar() {
        System.out.println("\nTentando entregar pedido " + id + "...");
        estadoAtual.entregar(this);
    }
    
    public void cancelar() {
        System.out.println("\nTentando cancelar pedido " + id + "...");
        estadoAtual.cancelar(this);
    }
    
    public void mostrarStatus() {
        System.out.println("Pedido " + id + " - Status: " + estadoAtual.getStatus());
    }
    
    void setEstado(EstadoDoPedido novoEstado) {
        this.estadoAtual = novoEstado;
    }
}