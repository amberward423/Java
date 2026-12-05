public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; };
        @Override public String toString() { return color; }
    }

    Color color = Color.RED;
    boolean capOn = true;

    public Pen(){

    }

   public Pen(Color color){
        this.color = color;
   }

   public void changeColor(Color color){
        this.color = color;
   }

   public String draw(){
        if (capOn == true){
            return "";
        }
        else{
            return "Drawing " + color;
        }
   }

   public void capOff(){
        this.capOn = false;
   }
    public void capOn(){
        this.capOn = true;
    }


}