package bateria;

public class Bateria {

    private int capacidad;
    private int nivel;

    public Bateria(int capacidad) {
        this.capacidad = capacidad;
        this.nivel = 100;
    }

    public int getNivel() {
        return nivel;
    }

    public void consumir(int cantidad) {
        if (nivel - cantidad < 0) {
            nivel = 0;
        } else {
            nivel -= cantidad;
        }
    }

    public void cargar(int cantidad) {
        if (nivel + cantidad > 100) {
            nivel = 100;
        } else {
            nivel += cantidad;
        }
    }
}
