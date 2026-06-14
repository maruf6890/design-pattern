package bridge;

public abstract class Box {
   public Color color;

   public Box(Color color){
       this.color = color;
   }
   abstract void draw();

}
