public  class Xcopy {
  public static void main (String[] args){
    int orig=42;
    Xcopy x=new Xcopy();
    int y=x.go(orig);
    System.out.println(orig+" "+y);
  }
  int go(int args){
    args=args*2;
    return args;
  }
}
