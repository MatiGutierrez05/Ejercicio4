import java.util.Scanner;

public class MainMotor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 3;
        Motor[] motores = new Motor[MAX];
        int indiceActual = 0;
        int opcion;

        do {
            System.out.println("\nPANEL DE CONTROL DE LOS MOTORES");
            System.out.println("1. Ensamblar nuevo motor");
            System.out.println("2. Panel de control (por índice)");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 1) {
                if (indiceActual < MAX) {
                    motores[indiceActual] = new Motor();
                    System.out.println("Motor ensamblado en la posición " + indiceActual);
                    indiceActual++;
                } else {
                    System.out.println("No hay más espacio en la fábrica.");
                }
            } else if (opcion == 2) {
                System.out.print("Seleccione el índice del motor (0 a " + (MAX - 1) + "): ");
                int index = Integer.parseInt(sc.nextLine());

                if (index >= 0 && index < indiceActual) {
                    motores[index].mostrarEstado();
                    System.out.print("¿Qué quiere hacer? (1: Encender, 2: Apagar, 3: Acelerar): ");
                    int accion = Integer.parseInt(sc.nextLine());

                    if (accion == 1) motores[index].encender();
                    else if (accion == 2) motores[index].apagar();
                    else if (accion == 3) {
                        System.out.print("Ingresa la nueva velocidad (0-100): ");
                        int vel = Integer.parseInt(sc.nextLine());
                        motores[index].ajustarVelocidad(vel);
                    }
                } else {
                    System.out.println("Índice incorrecto o motor inexistente.");
                }
            }
        } while (opcion != 3);
    }
}