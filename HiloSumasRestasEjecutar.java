public class HiloSumasRestasEjecutar {
    public static void main(String[] args) throws InterruptedException {
        Thread[] hilos = {
            new Thread(new HiloSumasRestas(100, "+"), "HiloSuma1"),
            new Thread(new HiloSumasRestas(100, "-"), "HiloResta2"),
            new Thread(new HiloSumasRestas(1,   "+"), "HiloSuma3"),
            new Thread(new HiloSumasRestas(1,   "-"), "HiloResta4")
        };

        for (Thread h : hilos) h.start();
        for (Thread h : hilos) h.join();   // esperar a todos antes de imprimir

        System.out.println("Resultado final: " + HiloSumasRestas.getNumero());
    }
}