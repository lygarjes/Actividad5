package bateria;

public class Smartphone {

    private String marca;
    private String modelo;
    private Bateria bateria;

    public Smartphone(String marca, String modelo, int capacidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = new Bateria(capacidad);
    }

    public int getNivelBateria() {
        return bateria.getNivel();
    }

    public void usar() {
        System.out.println("Usando " + marca + " " + modelo);
        bateria.consumir(15);
    }

    public void cargar() {
        System.out.println("Cargando " + marca + " " + modelo);
        bateria.cargar(20);
    }

    public void mostrarInfo() {
        System.out.println(marca + " " + modelo +
                " - Batería: " + getNivelBateria() + "%");
    }
}

