import java.util.ArrayList;
public class Person{
  String name;
  int age;
  Person(String name, int age){
    this.name=name;
    this.age=age;
  }
  int haveBirthday(){
    age++;
    System.out.printf("%s a maintenant %d ans.\n",name,age);
    return age;
  }
  void greet(Person other){
    System.out.printf("Bonjour %s, je suis %s!.\n",other.name,name);
  }
  void sayHello(){
    System.out.printf("Bonjour je m'appelle %s et j'ai %d ans.\n",name,age);
  }
  public static void main(String[] args){
    ArrayList<Person> group=new ArrayList<>();
    int i;
    int[] age={10,12,18,20,23};
    String [] name={"Samantha","Olivai","Ezechiel","Elysee","Junior"};
    for(i=0;i<5;i++){
      group.add(new Person(name[i], age[i]));
    }
    group.sort((p1,p2)->p1.age - p2.age);
    for(Person p:group){
      p.sayHello();
    }
    group.sort((p1,p2)->p1.name.compareTo(p2.name));
    for(Person p:group){
      p.sayHello();
    }
  }
}
