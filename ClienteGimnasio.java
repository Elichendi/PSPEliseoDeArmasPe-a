class ClienteGimnasio extends Thread {
    private final Sala sala;
    private final int id;

    ClienteGimnasio(Sala sala, int id) {
        this.sala = sala;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            sala.entrar(id);
            Thread.sleep((long) (1000 + Math.random() * 2000));   // entrena 1-3 s
            sala.salir(id);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}