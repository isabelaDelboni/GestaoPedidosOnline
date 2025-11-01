public class PedidoNovo implements EstadoDoPedido{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento confirmado! O pedido agora está pago.");
        pedido.setEstado(new PedidoPago());
    }
    
    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Calma aí! Precisa pagar antes de enviar...");
    }
    
    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Nem foi enviado ainda, quer delivery instantâneo?");
    }
    
    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado - nem saiu do lugar...");
        pedido.setEstado(new PedidoCancelado());
    }
    
    @Override
    public String getStatus() {
        return "Novo (aguardando pagamento)";
    }
}
