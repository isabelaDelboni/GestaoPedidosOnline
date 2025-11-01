public class PedidoEnviado implements EstadoDoPedido {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Já foi pago, relaxa!");
    }
    
    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Já está a caminho, não pode enviar de novo!");
    }
    
    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Entrega confirmada! Obrigado pela compra!");
        pedido.setEstado(new PedidoEntregue());
    }
    
    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Já foi enviado! Não dá mais para cancelar...");
    }
    
    @Override
    public String getStatus() {
        return "Enviado (a caminho do cliente)";
    }
}
