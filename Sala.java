class Sala 
{
    private final int aforoMaximo;
    private int personasDentro = 0;

    Sala(int aforoMaximo) {
        this.aforoMaximo = aforoMaximo;
    }

    synchronized void entrar(int cliente) throws InterruptedException {
        while (personasDentro >= aforoMaximo) {
            System.out.println("Cliente " + cliente + " espera: sala llena");
            wait();                           // sala llena: espera a que alguien salga
        }
        personasDentro++;
        System.out.println("Cliente " + cliente + " entra. Personas dentro: " + personasDentro);
    }

    synchronized void salir(int cliente) {
        personasDentro--;
        System.out.println("Cliente " + cliente + " sale. Personas dentro: " + personasDentro);
        notifyAll();                          // hay un hueco libre: avisa a los que esperan
    }
}