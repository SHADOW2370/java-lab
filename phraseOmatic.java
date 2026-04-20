public class phraseOmatic{
  public static void main(String[] args){
    String[] wordListOne={"24/7","multitier","30,000 foot","B-to-B","win-win","front-end","web-based","pervasive","smart","six-sigma","critical-path","dynamic"};
    String[] wordListTwo={"empowered","sticky","value-added","oriented","centric","distributed","clustered","branded","outside-the-box","positioned","networked","forcused","leveraged","aligned","targeted","shared","cooperative","accelerated"};
    String[] wordListThree={"process","tipping-point","solution","architecture","core competency","strategy","mindshare","portal","space","vision","paradigm","mission"};
    int oneLength=wordListOne.length;
    int twoLength=wordListTwo.length;
    int threeLength=wordListThree.length;
    int radn1=(int) (Math.random()*oneLength);
    int radn2=(int)(Math.random()*twoLength);
    int radn3=(int)(Math.random()*threeLength);
    String phrase=wordListOne[radn1]+" "+wordListTwo[radn2]+" "+wordListThree[radn3];
    System.out.println("what we need is a "+phrase);
  }

}