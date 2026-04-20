class drumkitTestDrive{
  boolean topHat=true;
  boolean snare=true;
  void playSnare(){
    System.out.println("bang bang ba-bang");
  }
  void playTopHat(){
    System.out.println("ding ding da-ding");
  }
}
public class drumKitTestDrive{
  public static void main(String[] args) {
    drumkitTestDrive d= new drumkitTestDrive();
    d.playSnare();
    d.playTopHat();
  }
}
