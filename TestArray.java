public class TestArray{
  public static void main(String[] args) {
    String[] island=new String[4];
    int[] index=new int[4];
    island[0]="Fiji";
    island[1]="Cozumel";
    island[2]="Bermuda";
    island[3]="Azores";
    index[0]=0;
    index[1]=1;
    index[2]=2;
    index[3]=3;
    int ref;
    int y=0;
    while(y<4){
      ref=index[y];
      System.out.println("island= "+island[ref]);
      y=y+1;
    }
  }
}