import java.util.List;
import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    private static StatisticList<Double> statisticList = new StatisticList<>();
    
    public static void main(String[] args) {
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    addNumber();
                    break;
                case 2:
                    displayAverage();
                    break;
                case 3:
                    displayMaximum();
                    break;
                case 4:
                    displayMinimum();
                    break;
                case 5:
                    displayMedian();
                    break;
                case 6:
                    displaySortedList();
                    break;
                case 0:
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Menu Utama ===");
        System.out.println("1. Tambah Angka");
        System.out.println("2. Tampilkan Rata-Rata");
        System.out.println("3. Tampilkan Nilai Maksimum");
        System.out.println("4. Tampilkan Nilai Minimum");
        System.out.println("5. Tampilkan Median");
        System.out.println("6. Tampilkan Daftar (Sorted)");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }
    
    private static int getMenuChoice() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void addNumber() {
        System.out.print("Masukkan angka: ");
        try {
            Number number = CLIUtil.getNumber();
            statisticList.add(number.doubleValue());
            System.out.println("Angka berhasil ditambahkan!");
        } catch (InvalidInputException e) {
            System.out.println("Input tidak valid: " + e.getMessage());
        }
    }
    
    private static void displayAverage() {
        try {
            double average = statisticList.getAverage();
            System.out.println("Rata-rata: " + average);
        } catch (EmptyListException e) {
            System.out.println("List is empty");
        }
    }
    
    private static void displayMaximum() {
        try {
            Double max = statisticList.getMax();
            System.out.println("Nilai Maksimum: " + max);
        } catch (EmptyListException e) {
            System.out.println("List is empty");
        }
    }
    
    private static void displayMinimum() {
        try {
            Double min = statisticList.getMin();
            System.out.println("Nilai Minimum: " + min);
        } catch (EmptyListException e) {
            System.out.println("List is empty");
        }
    }
    
    private static void displayMedian() {
        try {
            double median = statisticList.getMedian();
            System.out.println("Median: " + median);
        } catch (EmptyListException e) {
            System.out.println("List is empty");
        }
    }
    
    private static void displaySortedList() {
        List<Double> sortedList = statisticList.getSortedList();
        if (sortedList.isEmpty()) {
            System.out.println("List is empty");
        } else {
            System.out.println("Daftar (Sorted): " + sortedList);
        }
    }
}
