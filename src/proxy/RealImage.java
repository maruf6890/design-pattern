package proxy;

public class RealImage {
    public String fileName;
    RealImage( String fileName){
        this.fileName=fileName;
        loadFromDisk();
    }
    public void loadFromDisk(){
        System.out.println("Loading "+fileName);
    }
    public void display(){
        System.out.println("Displaying "+fileName);
    }
}
