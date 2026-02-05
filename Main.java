package bateria;

public class Main {

    public static void main(String[] args) {

        Smartphone phone1 = new Smartphone("Samsung", "S23", 4500);
        Smartphone phone2 = new Smartphone("Apple", "iPhone 14", 3200);

        System.out.println("Nivel inicial:");
        phone1.mostrarInfo();
        phone2.mostrarInfo();

        System.out.println("-------------");

        phone1.usar();
        phone1.usar();
        phone2.usar();

        System.out.println("Después de usar:");
        phone1.mostrarInfo();
        phone2.mostrarInfo();

        System.out.println("-------------");

        phone1.cargar();

        System.out.println("Después de cargar:");
        phone1.mostrarInfo();
        phone2.mostrarInfo();
    }
}

