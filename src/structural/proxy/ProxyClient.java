package structural.proxy;

interface IImage {
    void display();
}

class RealImage implements IImage {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        // heavy operation
        System.out.println("Real image loading from disk : "+ fileName);
    }

    @Override
    public void display() {
        System.out.println("Real image displaying... : "+ fileName);
    }
}

class ImageProxy implements IImage {
    private RealImage realImage;
    private String fileName;

    public ImageProxy(String fileName) {
        realImage = null;
        this.fileName = fileName;
    }

    @Override
    public void display() {
        // Lazy intialization of RealImage
        if (realImage == null)
            realImage = new RealImage(fileName);

        realImage.display();
    }
}

public class ProxyClient {

    public static void execute() {
        IImage image = new ImageProxy("image1.jpg");
        image.display();
    }

}
