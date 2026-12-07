import java.util.Random;

public class randomnumber{
  public static void main(String[] args){

    Random random = new Random();

    int number;
    int number2;
    int number3;
    double number4;
    boolean ishead;
      
      
    number = random.nextInt(1, 101);
    number2 = random.nextInt(1, 101);
    number3 = random.nextInt(1, 101);
    number4 = random.nextDouble(1.00,100.00);

    ishead = random.nextBoolean();

    if(ishead){
        System.out.println("HEADS");
    }
    else{
        System.out.println("TAILS");
    }
    System.out.println(number);
    System.out.println(number2);
    System.out.println(number3);
    System.out.println(number4);
  }
}
