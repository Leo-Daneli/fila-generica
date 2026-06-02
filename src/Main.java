public class Main {

    public static void main(String[] args) {

        // =============================================
        // FILA DE CLIENTES
        // =============================================
        System.out.println("===== FILA DE CLIENTES =====");

        Fila<Cliente> filaClientes = new Fila<>();
        filaClientes.adicionar(new Cliente("Leonardo Daneli", "111.222.333-44"));
        filaClientes.adicionar(new Cliente("Maria Silva", "555.666.777-88"));

        System.out.println("\n-- Listando todos os clientes --");
        filaClientes.listar();

        System.out.println("\n-- Primeiro da fila --");
        System.out.println(filaClientes.primeiro());

        System.out.println("\n-- Removendo próximo --");
        System.out.println("Removido: " + filaClientes.proximo());

        System.out.println("\n-- Listando após remoção --");
        filaClientes.listar();

        System.out.println("\n-- Quantidade restante: " + filaClientes.quantidade());

        // =============================================
        // FILA DE CHAMADOS
        // =============================================
        System.out.println("\n===== FILA DE CHAMADOS =====");

        Fila<Chamado> filaChamados = new Fila<>();
        filaChamados.adicionar(new Chamado(1001, "Sistema fora do ar"));
        filaChamados.adicionar(new Chamado(1002, "Erro ao emitir nota fiscal"));

        System.out.println("\n-- Listando todos os chamados --");
        filaChamados.listar();

        System.out.println("\n-- Primeiro da fila --");
        System.out.println(filaChamados.primeiro());

        System.out.println("\n-- Removendo próximo --");
        System.out.println("Removido: " + filaChamados.proximo());

        System.out.println("\n-- Listando após remoção --");
        filaChamados.listar();

        System.out.println("\n-- Quantidade restante: " + filaChamados.quantidade());

        // =============================================
        // FILA DE PEDIDOS
        // =============================================
        System.out.println("\n===== FILA DE PEDIDOS =====");

        Fila<Pedido> filaPedidos = new Fila<>();
        filaPedidos.adicionar(new Pedido(501, 149.90));
        filaPedidos.adicionar(new Pedido(502, 299.99));

        System.out.println("\n-- Listando todos os pedidos --");
        filaPedidos.listar();

        System.out.println("\n-- Primeiro da fila --");
        System.out.println(filaPedidos.primeiro());

        System.out.println("\n-- Removendo próximo --");
        System.out.println("Removido: " + filaPedidos.proximo());

        System.out.println("\n-- Listando após remoção --");
        filaPedidos.listar();

        System.out.println("\n-- Quantidade restante: " + filaPedidos.quantidade());
    }
}
