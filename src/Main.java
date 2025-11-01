public class Main {
    public static void main(String[] args) {
        System.out.println("INICIANDO SISTEMA DE PEDIDOS!\n");
        
        Pedido meuPedido = new Pedido("#2024001");
        meuPedido.mostrarStatus();
        
        meuPedido.pagar();
        meuPedido.mostrarStatus();
        
        meuPedido.enviar();
        meuPedido.mostrarStatus();
        
        meuPedido.entregar();
        meuPedido.mostrarStatus();
        
        meuPedido.pagar(); // Já foi pago!
        meuPedido.cancelar(); // Já foi entregue!
        
        System.out.println("\n--- NOVO PEDIDO ---");
        Pedido pedido2 = new Pedido("#2024002");
        pedido2.mostrarStatus();
        
        // Tentando enviar sem pagar
        pedido2.enviar();
        
        // Cancelando direto
        pedido2.cancelar();
        pedido2.mostrarStatus();
    }
}
