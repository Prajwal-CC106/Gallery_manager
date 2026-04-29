import java.util.*;

public class GalleryManager {
    private List<Image> images;

    // Constructor
    public GalleryManager() {
        images = new ArrayList<>();
    }

    // Add image
    public void addImage(Image img) {
        images.add(img);
        System.out.println("Image added successfully.");
    }

    // Delete image by name
    public void deleteImage(String name) {
        boolean removed = images.removeIf(img -> img.getName().equalsIgnoreCase(name));

        if (removed) {
            System.out.println("Image deleted.");
        } else {
            System.out.println("Image not found.");
        }
    }

    // View all images
    public void viewImages() {
        if (images.isEmpty()) {
            System.out.println("Gallery is empty.");
            return;
        }

        for (Image img : images) {
            img.display();
        }
    }

    // Sort by name
    public void sortByName() {
        images.sort(Comparator.comparing(Image::getName));
        System.out.println("Sorted by name.");
    }

    // Sort by size
    public void sortBySize() {
        images.sort(Comparator.comparingDouble(Image::getSize));
        System.out.println("Sorted by size.");
    }

    // Sort by date
    public void sortByDate() {
        images.sort(Comparator.comparing(Image::getDate));
        System.out.println("Sorted by date.");
    }
}