
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <signal.h>

int main()
{
    int pipe2[2], pipe3[2], ack[2];
    pid_t pid2, pid3;
    int numero;
    char confirmacion;

    // Crear los pipes
    pipe(pipe2);
    pipe(pipe3);
    pipe(ack);

    // Crear proceso P2
    pid2 = fork();

    if (pid2 == 0)
    {
        // P2: recibe numeros pares
        close(pipe2[1]);
        close(pipe3[0]);
        close(pipe3[1]);
        close(ack[0]);

        signal(SIGTERM, SIG_DFL);

        while (read(pipe2[0], &numero, sizeof(int)) > 0)
        {
            printf("Numero par %d recibido por el proceso P2 con pid %d\n",
                   numero, getpid());
            fflush(stdout);

            // Confirmar que se ha procesado
            confirmacion = 'X';
            write(ack[1], &confirmacion, 1);
        }

        close(pipe2[0]);
        close(ack[1]);
        exit(0);
    }

    // Crear proceso P3
    pid3 = fork();

    if (pid3 == 0)
    {
        // P3: recibe numeros impares
        close(pipe3[1]);
        close(pipe2[0]);
        close(pipe2[1]);
        close(ack[0]);

        signal(SIGTERM, SIG_DFL);

        while (read(pipe3[0], &numero, sizeof(int)) > 0)
        {
            printf("Numero impar %d recibido por el proceso P3 con pid %d\n",
                   numero, getpid());
            fflush(stdout);

            // Confirmar que se ha procesado
            confirmacion = 'X';
            write(ack[1], &confirmacion, 1);
        }

        close(pipe3[0]);
        close(ack[1]);
        exit(0);
    }

    // P1: proceso padre
    close(pipe2[0]);
    close(pipe3[0]);
    close(ack[1]);

    while (1)
    {
        printf("Introduce numero: ");
        fflush(stdout);

        scanf("%d", &numero);

        if (numero == 0)
        {
            break;
        }

        // Enviar el numero al hijo correspondiente
        if (numero % 2 == 0)
        {
            write(pipe2[1], &numero, sizeof(int));
        }
        else
        {
            write(pipe3[1], &numero, sizeof(int));
        }

        // Esperar confirmacion del hijo
        read(ack[0], &confirmacion, 1);
    }

    // Cerrar los pipes de escritura
    close(pipe2[1]);
    close(pipe3[1]);
    close(ack[0]);

    // Enviar señales de terminacion
    printf("Mandando señal de terminacion al proceso hijo P2 con pid %d\n", pid2);
    kill(pid2, SIGTERM);

    printf("Mandando señal de terminacion al proceso hijo P3 con pid %d\n", pid3);
    kill(pid3, SIGTERM);

    // Esperar a los hijos
    waitpid(pid2, NULL, 0);
    waitpid(pid3, NULL, 0);

    printf("Fin proceso padre con pid %d\n", getpid());

    return 0;
}
