public class Motor {
    private boolean encendido;
    private int velocidad;

    public Motor() {
        this.encendido = false;
        this.velocidad = 0;
    }

    public void encender() {
        this.encendido = true;
        System.out.println("Motor arrancando...");
    }

    public void apagar() {
        this.encendido = false;
        this.velocidad = 0;
        System.out.println("Motor apagado.");
    }

    public void ajustarVelocidad(int nuevaVelocidad) {
        if (encendido) {
            if (nuevaVelocidad >= 0 && nuevaVelocidad <= 100) {
                this.velocidad = nuevaVelocidad;
                System.out.println("Velocidad ajustada a: " + velocidad + " RPM");
            } else {
                System.out.println("Peligro: La velocidad debe estar entre 0 y 100.");
            }
        } else {
            System.out.println("Error: Encienda el motor primero antes de acelerar.");
        }
    }

    public void mostrarEstado() {
        String estado = encendido ? "Encendido" : "Apagado";
        System.out.println("Estado del Motor: " + estado + " Velocidad: " + velocidad + " RPM");
    }
}