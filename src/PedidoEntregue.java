public class PedidoEntregue implements EstadoDoPedido {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Já foi pago e entregue! Tudo certo.");
    }
    
    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Já foi entregue! Quer enviar de novo?");
    }
    
    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Já foi entregue! Espero que tenha gostado!");
    }
    
    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Já foi entregue! Não pode mais cancelar.");
    }
    
    @Override
    public String getStatus() {
        return "Entregue (missão cumprida!)";
    }
}
