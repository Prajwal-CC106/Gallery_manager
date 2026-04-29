import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GalleryManager gallery = new GalleryManager();

        while (true) {
            System.out.println("\n--- Gallery Menu ---");
            System.out.println("1. Add Image");
            System.out.println("2. Delete Image");
            System.out.println("3. View Images");
            System.out.println("4. Sort by Name");
            System.out.println("5. Sort by Size");
            System.out.println("6. Sort by Date");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter image name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter image size (KB): ");
                    double size = sc.nextDouble();
                    sc.nextLine();

                    Date date = new Date(); // current date
                    Image img = new Image(name, size, date);

                    gallery.addImage(img);
                    break;

                case 2:
                    System.out.print("Enter image name to delete: ");
                    String delName = sc.nextLine();
                    gallery.deleteImage(delName);
                    break;

                case 3:
                    gallery.viewImages();
                    break;

                case 4:
                    gallery.sortByName();
                    break;

                case 5:
                    gallery.sortBySize();
                    break;

                case 6:
                    gallery.sortByDate();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}