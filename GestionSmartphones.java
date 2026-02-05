package gestionsmartphones.Smartphones;

public class GestionSmartphones {
    public static void main(String[] args) {

        Chip chip1 = new Chip("123-456-789", "Movistar");
        Chip chip2 = new Chip("987-654-321", "Claro");

        Smartphone phone1 = new Smartphone("Samsung", "Galaxy S23");
        Smartphone phone2 = new Smartphone("Apple", "iPhone 14");

        phone1.insertarChip(chip1);
        phone2.insertarChip(chip2);

        phone1.llamar("555-555-555");
        phone2.llamar("111-111-111");
    }
}
