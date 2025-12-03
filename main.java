import java.util.ArrayList;
import java.util.Scanner;

class QuantumObject {
    String name;
    double energy;

    QuantumObject(String name, double energy) {
        this.name = name;
        this.energy = energy;
    }
}

public class Main {
    static ArrayList<QuantumObject> inventory = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== KUANTUM AMBARI ===");
            System.out.println("1. Yeni Nesne Ekle");
            System.out.println("2. Envanteri Listele");
            System.out.println("3. Nesneyi Analiz Et");
            System.out.println("4. Acil Soğutma");
            System.out.println("5. Çıkış");
            System.out.print("Seçim: ");

            String secim = scanner.nextLine();

            switch (secim) {
                case "1": addObject(); break;
                case "2": listInventory(); break;
                case "3": analyzeObject(); break;
                case "4": emergencyCool(); break;
                case "5": return;
                default: System.out.println("Hatalı seçim!");
            }
        }
    }

    static void addObject() {
        System.out.print("Nesne adı: ");
        String name = scanner.nextLine();
        System.out.print("Enerji seviyesi: ");
        double energy = Double.parseDouble(scanner.nextLine());

        inventory.add(new QuantumObject(name, energy));
        System.out.println("Nesne eklendi!");
    }

    static void listInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Envanter boş.");
            return;
        }
        for (QuantumObject item : inventory) {
            System.out.println(item.name + " - Enerji: " + item.energy);
        }
    }

    static void analyzeObject() {
        System.out.print("Analiz edilecek nesne adı: ");
        String name = scanner.nextLine();

        for (QuantumObject item : inventory) {
            if (item.name.equals(name)) {
                System.out.println("Analiz tamamlandı: " + item.name + " | Enerji: " + item.energy);
                return;
            }
        }
        System.out.println("Nesne bulunamadı.");
    }

    static void emergencyCool() {
        System.out.println("Acil soğutma başlatıldı... Sistem soğutuldu!");
    }
}
