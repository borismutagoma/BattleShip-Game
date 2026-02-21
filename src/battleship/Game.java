package battleship;
import java.util.Scanner;

public class Game{

    /** create Scanner for the game for inputs */
    Scanner input = new Scanner(System.in);
    
    /** constructor of game */

    public Game(){}


    /** plays the game */
    
    public void Play(Board B){  
        boolean isFinished = false;
        while (!(isFinished)){
            System.out.println(B.display());
            System.out.println("entrer une ligner : ");
            int x = input.nextInt();
            System.out.println("entrer une colonne : ");
            int y = input.nextInt();
            Position pos = new Position(x,y);
            try{
                B.attackShipOnBoard(pos);
                System.out.println(B.getCell(pos).getState());
            }
            catch(InvalidPositionException e){
                System.out.println("veuiller saisir une position valide");
            }
            isFinished = B.noMoreShips();
        }
        System.out.println("vous avez fait" + Integer.toString(B.nbHits()) + "cout" );    
    
    }


}