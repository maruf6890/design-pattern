package proxy;

public class ProxyMain {
    public static void main(String[] args) {
        Proxyimage image = new Proxyimage ("test_image.jpg");
        //image will be loaded from disk
        image.display();
        //image will not be loaded from disk
        image.display();
    }
}
