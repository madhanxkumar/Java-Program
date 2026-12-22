
class CloudFile {
    static final double MAX_SIZE = 1000;

    String fileName;
    double size;

    CloudFile(String name, double size) {
        fileName = name;
        this.size = size;
    }

    boolean validateFile() {
        return size > 0 && size <= MAX_SIZE;
    }

    double calculateCost() {
        return 0;
    }

    void display() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + size + " MB");

        if (validateFile()) {
            System.out.println("Storage Cost: " + calculateCost());
        } else {
            System.out.println("Invalid File Size");
        }
    }
}

class ImageFile extends CloudFile {

    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return size * 0.10;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return size * 0.50;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return size * 0.05;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {

        CloudFile[] files = {
            new ImageFile("Photo.jpg", 100),
            new VideoFile("Movie.mp4", 500),
            new DocumentFile("Notes.pdf", 50)
        };

        for (CloudFile f : files) {
            f.display();
            System.out.println();
        }
    }
}
