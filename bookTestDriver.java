class book{
  String title;
  String author;
}
class bookTestDriver{
  public static void main(String[] args){
    book[] myBooks=new book[3];
    myBooks[0]=new book();
    myBooks[1]=new book();
    myBooks[2]=new book();
    int x=0;
    myBooks[0].title="The grapes of java";
    myBooks[0].author="bob";
    myBooks[1].title="The java gatspy";
    myBooks[2].title="The java cookBook";
    myBooks[1].author="sue";
    myBooks[2].author="ian";
      while(x < 3){
    System.out.print(myBooks[x].title);
    System.out.print(" by ");
    System.out.println(myBooks[x].author);
    x=x+1;
  }
  }

}