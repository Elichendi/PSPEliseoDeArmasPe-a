public class GimnasioMain 
{
    public static void main(String[] args) throws InterruptedException {
        Sala sala = new Sala(5);
        ClienteGimnasio[] clientes = new ClienteGimnasio[20];

        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new ClienteGimnasio(sala, i + 1);
            clientes[i].start();
        }

        for (ClienteGimnasio c : clientes) c.join();

        System.out.println("Todos los clientes han entrenado. Gimnasio cerrado.");
    }
}