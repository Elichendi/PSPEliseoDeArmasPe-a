class Supermercado {
    private final boolean[] cajaOcupada;

    Supermercado(int numCajas) {
        cajaOcupada = new boolean[numCajas];   // todas false = libres
    }

    // Devuelve el número de caja (1..N) que se le ha asignado al cliente
    synchronized int entrarEnCaja(int cliente) throws InterruptedException {
        System.out.println("Cliente " + cliente + " entra en la cola de espera");

        int caja;
        while ((caja = buscarCajaLibre()) == -1) {
            wait();                       // no hay cajas libres: espera
        }

        cajaOcupada[caja] = true;
        System.out.println("Caja " + (caja + 1) + " atendiendo al cliente " + cliente);
        return caja;
    }

    synchronized void salirDeCaja(int caja, int cliente) {
        cajaOcupada[caja] = false;
        System.out.println("Caja " + (caja + 1) + " terminó con el cliente " + cliente);
        notifyAll();                      // avisa a los clientes en espera
    }

    private int buscarCajaLibre() {
        for (int i = 0; i < cajaOcupada.length; i++) {
            if (!cajaOcupada[i]) return i;
        }
        return -1;
    }
}