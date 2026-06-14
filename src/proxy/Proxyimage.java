package proxy;

public class Proxyimage {
        RealImage realImage;
        String fileName;
        Proxyimage(String fileName){
            this.fileName=fileName;
        }
        void display(){
            if(realImage==null){
                realImage=new RealImage(fileName);
            }
            realImage.display();
        }
}
