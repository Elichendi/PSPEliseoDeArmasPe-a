public class HiloSumasRestas implements Runnable {
    private static int numero = 1000;
    private static final Object LOCK = new Object();

    private int numveces;
    private String operacion;

    public HiloSumasRestas(int numveces, String operacion) {
        this.numveces = numveces;
        this.operacion = operacion;
    }

    public int incrementar(int numveces) {
        for (int i = 0; i < numveces; i++) {
            numero++;
        }
        return numero;
    }

    public int decrementar(int numveces) {
        for (int i = 0; i < numveces; i++) {
            numero--;
        }
        return numero;
    }

    @Override
    public void run() {
        if (operacion.equals("+")) {
            incrementar(numveces);
        } else if (operacion.equals("-")) {
            decrementar(numveces);
        }
    }

    public static int getNumero() {
        return numero;
    }
}