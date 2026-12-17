public class HiloParImpar implements Runnable {
    private int tipo;

    public HiloParImpar(int tipo) {
        this.tipo = tipo;
    }

    @Override
    public void run() {
        String nombre = Thread.currentThread().getName();
        if (tipo == 1) {
            for (int i = 2; i <= 100; i += 2) {
                System.out.println("HILO " + nombre + " generando número par " + i);
                dormir();
            }
        } else if (tipo == 2) {
            for (int i = 101; i <= 199; i += 2) {
                System.out.println("HILO " + nombre + " generando número impar " + i);
                dormir();
            }
        }
    }

    private void dormir() {
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}