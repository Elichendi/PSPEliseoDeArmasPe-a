public class SupermercadoMain {
    public static void main(String[] args) throws InterruptedException {
        Supermercado s = new Supermercado(3);
        Cliente[] clientes = new Cliente[15];

        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new Cliente(s, i + 1);
            clientes[i].start();
        }

        for (Cliente c : clientes) c.join();      // esperar a que todos terminen

        System.out.println("Supermercado cerrado.");
    }
}