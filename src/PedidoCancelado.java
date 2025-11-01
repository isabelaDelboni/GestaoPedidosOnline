public class PedidoCancelado implements EstadoDoPedido {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pedido cancelado não pode ser pago!");
    }
    
    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido cancelado não pode ser enviado!");
    }
    
    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Pedido cancelado não pode ser entregue!");
    }
    
    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Já está cancelado...");
    }
    
    @Override
    public String getStatus() {
        return "Cancelado (fim da linha)";
    }
}

