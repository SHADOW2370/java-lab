class guessingGame{
  Player p1;
  Player p2;
  Player p3;
  public void gameStarting(){
    p1 = new Player();
    p2 = new Player();
    p3 = new Player();
    int guessp1=0;
    int guessp2=0;
    int guessp3=0;
    boolean p1isRight=false;
    boolean p2isRight=false;
    boolean p3isRight=false;
    int targetNUmber=(int) (Math.random()*10);
    System.out.println("I'm thinking about a number between 0 and 9...");
    while(true){
      System.out.println("Number to guess is "+targetNUmber);
      p1.guess();
      p2.guess();
      p3.guess();
      guessp1=p1.number;
      guessp2=p2.number;
      guessp3=p3.number;
      System.out.println("player 1 guessed "+guessp1);
      System.out.println("player 2 guessed "+guessp2);
      System.out.println("player 3 guessed "+guessp3);
      if(guessp1==targetNUmber){
        p1isRight=true;
      }
      if(guessp2==targetNUmber){
        p2isRight=true;
      }
      if(guessp3==targetNUmber){
        p3isRight=true;
      }
      if(p1isRight || p2isRight || p3isRight){
        System.out.println("We have a winner");
        System.out.println("player 1 get it right? "+p1isRight);
        System.out.println("player 2 get it right? "+p2isRight);
        System.out.println("player 3 get it right? "+p3isRight);
        System.out.println("Game is over.");
        break;
      }else{
         System.out.println("Players will have to try again.");
      }
    }
  }
  public class Player{
    int number=0;
    public void guess(){
      number=(int)(Math.random()*10);
      System.out.println("I'm guessing "+number);
    }
  } 
}
public class gamelauncher{
    public static void main(String[] args){
      guessingGame game= new guessingGame();
      game.gameStarting();
    }

  }

