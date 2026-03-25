import java.util.Random;
import static java.lang.Thread.sleep;
import java.util.Scanner;
public class game {
  static int player_x = 10;
  static int player_y = 5;  
  static Scanner s2 = new Scanner(System.in);
  static Random s3 = new Random();
    static int food_x = 5;
    static int food_y = 5;
  
  public static void main(String[]args) throws InterruptedException{
      game s1 = new game();
      while(true){
      s1.clearScreen();
      s1.map();
      s1.movement();
      sleep(500);
      }
    }
   
    public static void spawnFood() {
       food_y = s3.nextInt(1, 9);
        food_x = s3.nextInt(1, 19);
    }

    public void map(){
      

        
        
        for(int i = 0;i < 10;i++){
        for(int j = 0;j < 20;j++){
          
          if(i == 0|| i == 9 || j == 0 || j == 19){
            System.out.print("#");
          }
          else if(player_x == food_x && player_y == food_y){
            spawnFood();
           }
          else if( i == food_y && j == food_x){
              System.out.print("F");
           }
           
          else if(i == player_y  && j == player_x){
            System.out.print("S");
          }
          else {
            System.out.print(" ");
          }
        }
    System.out.println("");
    }
   }
   public static void movement(){
    System.out.println("enter where to move");
    char input = s2.next().charAt(0);
        if (input == 's'){
           player_y = player_y + 1;
        }
        else if(input == 'w') {
          player_y = player_y - 1;
        }
        else if(input == 'd'){
          player_x = player_x +1;
        }
        else{
          player_x = player_x - 1;
         }
   }
   
   public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
}
   
  }