public class HiloParImparEjecutar 
{
    public static void main(String[] args) {
        Thread pares   = new Thread(new HiloParImpar(1), "pares");
        Thread impares = new Thread(new HiloParImpar(2), "impares");

        pares.start();
        impares.start();
    }
}