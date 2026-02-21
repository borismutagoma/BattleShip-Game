package battleship;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import battleship.*;

public class BoardTest{
    @Test
    public void placeShipisOk(){
        Ship  s1 = new Ship(2,Orientation.VERTICAL);
        Board b = new Board(4,5);
        b.fill();
        b.placeShip(new Position(0,0),s1);
        assertSame(s1,b.getGrid()[0][0]);
        assertSame(s1,b.getGrid()[1][0]);
    }

    @Test
    public void placeShipisNotOk() throws InvalidPositionExecption{
        Ship  s1 = new Ship(2,Orientation.VERTICAL);
        Board b = new Board(3,3);
        b.fill();
        assertThrows(InvalidPositionExecption.class,
                    () -> b.placeShip(s1,new Position(2,0)));
        
    }

    @Test
    public void positionisAttackedOnShip(){
        Ship s = new Ship(2, Orientation.HORIZONTAL);
        Board b = new Board(3, 3);
        b.fill();
        b.placeShip(s, new Position(0, 0), Orientation.HORIZONTAL);
        b.attackShipOnBoard(new Position(0, 1));
        assertEquals(b.getCell(new Position(0, 1)).getState(),Shoot.HIT);
    }
    @Test
    public void positionisAttackedMissed(){
        Ship s = new Ship(2, Orientation.HORIZONTAL);
        Board b = new Board(3, 3);
        b.fill();
        b.placeShip(s, new Position(0, 0), Orientation.HORIZONTAL);
        b.attackShipOnBoard(new Position(1,0));
        assertEquals(b.getCell(new Position(1,0)).getState(),Shoot.MISSED);
    }

    
} 

