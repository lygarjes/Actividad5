package gestionsmartphones.Smartphones;

public class Chip {
    private String numeroTelefono;
    private String operador;

    public Chip(String numeroTelefono, String operador) {
        this.numeroTelefono = numeroTelefono;
        this.operador = operador;
    }

    public void llamar(String numero) {
        System.out.println("Llamando desde " + numeroTelefono +
                           " hacia " + numero +
                           " usando el operador " + operador);
    }
}
