public class PedidoPago implements EstadoDoPedido {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Já tá pago, amigo! Não pague duas vezes...");
    }
    
    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado! Agora é torcer para chegar bem.");
        pedido.setEstado(new PedidoEnviado());
    }
    
    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Primeiro precisa enviar, depois entregar!");
    }
    
    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Cancelado após pagamento? Vamos estornar...");
        pedido.setEstado(new PedidoCancelado());
    }
    
    @Override
    public String getStatus() {
        return "Pago (aguardando envio)";
    }
}