class Cliente extends Thread {
    private final Supermercado super_;
    private final int id;

    Cliente(Supermercado s, int id) {
        this.super_ = s;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            int caja = super_.entrarEnCaja(id);   // puede bloquearse aquí
            Thread.sleep(5000);                   // pagando (5 s), FUERA del synchronized
            super_.salirDeCaja(caja, id);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}